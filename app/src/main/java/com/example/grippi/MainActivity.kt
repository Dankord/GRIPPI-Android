
package com.example.grippi

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity


data class CrimeReport(
    val reportId: String,
    val reportingOfficer: String,
    val station: String,
    val category: String,
    val level: String,
    val date: String,
    val time: String,
    val location: String,
    val description: String
)

class MainActivity : AppCompatActivity() {

    // Main sections
    private lateinit var reportListSection: LinearLayout
    private lateinit var reportFormSection: LinearLayout

    // Form sections
    private lateinit var informationSection: LinearLayout
    private lateinit var classificationSection: LinearLayout
    private lateinit var locationSection: LinearLayout

    // Information inputs for the cri me
    private lateinit var reportingOfficerInput: EditText
    private lateinit var stationSpinner: Spinner
    private lateinit var incidentDateInput: EditText
    private lateinit var incidentTimeInput: EditText
    private lateinit var incidentLevelSpinner: Spinner
    private lateinit var descriptionInput: EditText

    // Classification
    private lateinit var crimeCategorySpinner: Spinner

    // Location
    private lateinit var crimeLocationInput: EditText

    // Buttons and displays
    private lateinit var addReportButton: Button
    private lateinit var backButton: Button
    private lateinit var nextButton: Button
    private lateinit var exitFormButton: Button
    private lateinit var stepIndicator: TextView
    private lateinit var reportContainer: LinearLayout

    // Current form step
    private var currentStep = 1

    // Temporary report storage
    private val reports = mutableListOf<CrimeReport>()

    // Report ID counter
    private var reportCounter = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        initializeDropdowns()
        initializeButtons()

        displayReports()
    }

    // Connect XML components to Kotlin variables
    private fun initializeViews() {

        reportListSection = findViewById(R.id.reportListSection)
        reportFormSection = findViewById(R.id.reportFormSection)

        informationSection = findViewById(R.id.informationSection)
        classificationSection = findViewById(R.id.classificationSection)
        locationSection = findViewById(R.id.locationSection)

        reportingOfficerInput = findViewById(R.id.reportingOfficerInput)
        stationSpinner = findViewById(R.id.stationSpinner)
        incidentDateInput = findViewById(R.id.incidentDateInput)
        incidentTimeInput = findViewById(R.id.incidentTimeInput)
        incidentLevelSpinner = findViewById(R.id.incidentLevelSpinner)
        descriptionInput = findViewById(R.id.descriptionInput)

        crimeCategorySpinner = findViewById(R.id.crimeCategorySpinner)

        crimeLocationInput = findViewById(R.id.crimeLocationInput)

        addReportButton = findViewById(R.id.addReportButton)
        backButton = findViewById(R.id.backButton)
        nextButton = findViewById(R.id.nextButton)
        exitFormButton = findViewById(R.id.exitFormButton)

        stepIndicator = findViewById(R.id.stepIndicator)
        reportContainer = findViewById(R.id.reportContainer)
    }

    // Set up dropdown choices
    private fun initializeDropdowns() {

        val stations = listOf(
            "Select Station",
            "Sub-station 1",
            "Sub-station 2",
            "Sub-station 3",
            "Sub-station 4",
            "Sub-station 5",
            "Sub-station 6",
            "Sub-station 7"
        )

        val incidentLevels = listOf(
            "Select Crime Level",
            "Attempted",
            "Frustrated",
            "Consummated"
        )

        val crimeCategories = listOf(
            "Select Crime Category",
            "Theft",
            "Robbery",
            "Physical Injury",
            "Carnapping",
            "Other"
        )

        val stationAdapter = ArrayAdapter(
            this,
            R.layout.spinner_item,
            stations
        )

        val levelAdapter = ArrayAdapter(
            this,
            R.layout.spinner_item,
            incidentLevels
        )

        val categoryAdapter = ArrayAdapter(
            this,
            R.layout.spinner_item,
            crimeCategories
        )

        stationAdapter.setDropDownViewResource(
            R.layout.spinner_dropdown_item
        )

        levelAdapter.setDropDownViewResource(
            R.layout.spinner_dropdown_item
        )

        categoryAdapter.setDropDownViewResource(
            R.layout.spinner_dropdown_item
        )

        stationSpinner.adapter = stationAdapter
        incidentLevelSpinner.adapter = levelAdapter
        crimeCategorySpinner.adapter = categoryAdapter
    }

    // Set up button click events
    private fun initializeButtons() {

        addReportButton.setOnClickListener {
            openReportForm()
        }

        nextButton.setOnClickListener {
            moveToNextStep()
        }

        backButton.setOnClickListener {
            moveToPreviousStep()
        }
        exitFormButton.setOnClickListener {
            reportFormSection.visibility = View.GONE
            reportListSection.visibility = View.VISIBLE

            currentStep = 1
            updateFormStep()
        }
    }

    // Open the crime report form
    private fun openReportForm() {

        reportListSection.visibility = View.GONE
        reportFormSection.visibility = View.VISIBLE

        currentStep = 1
        updateFormStep()
    }

    // go to the next form section
    private fun moveToNextStep() {

        if (!validateCurrentStep()) {
            return
        }

        if (currentStep < 3) {
            currentStep++
            updateFormStep()
        } else {
            submitReport()
        }
    }

    // go to the previous form section
    private fun moveToPreviousStep() {

        if (currentStep > 1) {
            currentStep--
            updateFormStep()
        } else {
            reportFormSection.visibility = View.GONE
            reportListSection.visibility = View.VISIBLE
        }
    }

    // Show the right form section
    private fun updateFormStep() {

        informationSection.visibility =
            if (currentStep == 1) View.VISIBLE else View.GONE

        classificationSection.visibility =
            if (currentStep == 2) View.VISIBLE else View.GONE

        locationSection.visibility =
            if (currentStep == 3) View.VISIBLE else View.GONE

        stepIndicator.text = when (currentStep) {
            1 -> "01 Incident Information"
            2 -> "02 Incident Classification"
            else -> "03 Incident Location"
        }

        backButton.visibility =
            if (currentStep == 1) View.GONE else View.VISIBLE

        nextButton.text =
            if (currentStep == 3) "Submit Report" else "Next"
    }

    // Validate the current form section
    private fun validateCurrentStep(): Boolean {

        when (currentStep) {

            // Step 1: Information
            1 -> {

                if (stationSpinner.selectedItemPosition == 0) {
                    Toast.makeText(
                        this,
                        "Please select a station.",
                        Toast.LENGTH_SHORT
                    ).show()
                    return false
                }

                if (incidentDateInput.text.toString().trim().isEmpty()) {
                    incidentDateInput.error = "Incident date is required"
                    return false
                }

                if (incidentTimeInput.text.toString().trim().isEmpty()) {
                    incidentTimeInput.error = "Incident time is required"
                    return false
                }

                if (incidentLevelSpinner.selectedItemPosition == 0) {
                    Toast.makeText(
                        this,
                        "Please select an incident level.",
                        Toast.LENGTH_SHORT
                    ).show()
                    return false
                }

                if (descriptionInput.text.toString().trim().isEmpty()) {
                    descriptionInput.error = "Description is required"
                    return false
                }
            }

            // Step 2: Classification
            2 -> {

                if (crimeCategorySpinner.selectedItemPosition == 0) {
                    Toast.makeText(
                        this,
                        "Please select a crime category.",
                        Toast.LENGTH_SHORT
                    ).show()
                    return false
                }
            }

            // Step 3: Location
            3 -> {

                if (crimeLocationInput.text.toString().trim().isEmpty()) {
                    crimeLocationInput.error = "Crime location is required"
                    return false
                }
            }
        }

        return true
    }

    // Generate and submit the crime report

    private fun submitReport() {

        val reportId = "CR-DEMO-" +
                reportCounter.toString().padStart(3, '0')

        val report = CrimeReport(
            reportId = reportId,
            reportingOfficer = reportingOfficerInput.text.toString().trim(),
            station = stationSpinner.selectedItem.toString(),
            category = crimeCategorySpinner.selectedItem.toString(),
            level = incidentLevelSpinner.selectedItem.toString(),
            date = incidentDateInput.text.toString().trim(),
            time = incidentTimeInput.text.toString().trim(),
            location = crimeLocationInput.text.toString().trim(),
            description = descriptionInput.text.toString().trim()
        )

        reports.add(report)
        reportCounter++

        Toast.makeText(
            this,
            "Crime report successfully generated!",
            Toast.LENGTH_SHORT
        ).show()

        clearForm()
        displayReports()

        reportFormSection.visibility = View.GONE
        reportListSection.visibility = View.VISIBLE
    }


    // Display generated report cards

    private fun displayReports() {

        reportContainer.removeAllViews()

        for (report in reports) {

            // Main card shown
            val reportCard = LinearLayout(this)
            reportCard.orientation = LinearLayout.VERTICAL
            reportCard.setPadding(
                dp(16), dp(16), dp(16), dp(16)
            )

            reportCard.setBackgroundColor(
                Color.rgb(8, 47, 73)
            )

            // Card spacing for the style
            val cardParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            cardParams.bottomMargin = dp(12)
            reportCard.layoutParams = cardParams

            // Report ID
            val reportIdText = TextView(this)
            reportIdText.text = report.reportId
            reportIdText.textSize = 16f
            reportIdText.setTextColor(Color.WHITE)
            reportIdText.setTypeface(null, android.graphics.Typeface.BOLD)

            reportCard.addView(reportIdText)

            // Date and time summary
            val dateTimeText = TextView(this)
            dateTimeText.text = "${report.date}  •  ${report.time}"
            dateTimeText.textSize = 14f
            dateTimeText.setTextColor(Color.LTGRAY)

            val dateParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            dateParams.topMargin = dp(8)
            dateTimeText.layoutParams = dateParams

            reportCard.addView(dateTimeText)

            // tap click whatever teller for the user
            val tapText = TextView(this)
            tapText.text = "Tap to view report details"
            tapText.textSize = 12f
            tapText.setTextColor(Color.rgb(148, 163, 184))

            val tapParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            tapParams.topMargin = dp(8)
            tapText.layoutParams = tapParams

            reportCard.addView(tapText)

            // Full report details (hidden firstly)
            val detailsText = TextView(this)

            detailsText.text = """
            Reporting Officer: ${report.reportingOfficer}
            Station: ${report.station}

            Crime Category: ${report.category}
            Crime Level: ${report.level}

            Incident Date: ${report.date}
            Incident Time: ${report.time}

            Crime Location: ${report.location}

            Incident Description:
            ${report.description}
        """.trimIndent()

            detailsText.textSize = 14f
            detailsText.setTextColor(Color.WHITE)
            detailsText.visibility = View.GONE

            val detailsParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            detailsParams.topMargin = dp(16)
            detailsText.layoutParams = detailsParams

            reportCard.addView(detailsText)

            // Expand or collapse the card when cklicked
            reportCard.setOnClickListener {

                if (detailsText.visibility == View.GONE) {
                    detailsText.visibility = View.VISIBLE
                    tapText.text = "Tap to hide report details"
                } else {
                    detailsText.visibility = View.GONE
                    tapText.text = "Tap to view report details"
                }
            }

            reportCard.isClickable = true
            reportCard.isFocusable = true

            reportContainer.addView(reportCard)
        }
    }

    // Convert dp values into pixels
    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }


    // Clear form inputs after submission
    private fun clearForm() {
        // Keep the prefilled reporting officer for the sample
        incidentDateInput.text.clear()
        incidentTimeInput.text.clear()
        descriptionInput.text.clear()
        crimeLocationInput.text.clear()

        // Reset dropdowns
        stationSpinner.setSelection(0)
        incidentLevelSpinner.setSelection(0)
        crimeCategorySpinner.setSelection(0)

        currentStep = 1
        updateFormStep()
    }
}
