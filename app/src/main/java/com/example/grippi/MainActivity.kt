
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
//    TASK 4: Create the connection between XML file and the main (Tang)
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

    // Temporary report storage since database is not allowed
    private val reports = mutableListOf(
        CrimeReport(
            reportId = "CR-DEMO-001",
            reportingOfficer = "Officer Juan Dela Cruz",
            station = "Sub-station 1",
            category = "Theft",
            level = "Consummated",
            date = "2026-12-10",
            time = "09:30",
            location = "Meycauayan City, Bulacan",
            description = "A reported theft involving a missing mobile phone inside a residential area."
        ),

        CrimeReport(
            reportId = "CR-DEMO-002",
            reportingOfficer = "Officer Maria Santos",
            station = "Sub-station 2",
            category = "Robbery",
            level = "Attempted",
            date = "2026-12-11",
            time = "14:45",
            location = "Barangay Malhacan, Meycauayan",
            description = "An attempted robbery was reported near a local commercial establishment."
        ),

        CrimeReport(
            reportId = "CR-DEMO-003",
            reportingOfficer = "Officer Pedro Reyes",
            station = "Sub-station 3",
            category = "Physical Injury",
            level = "Consummated",
            date = "2026-12-12",
            time = "18:20",
            location = "Barangay Calvario, Meycauayan",
            description = "A physical injury incident was reported following an altercation."
        ),

        CrimeReport(
            reportId = "CR-DEMO-004",
            reportingOfficer = "Officer Ana Garcia",
            station = "Sub-station 4",
            category = "Carnapping",
            level = "Frustrated",
            date = "2026-12-13",
            time = "21:15",
            location = "Barangay Camalig, Meycauayan",
            description = "A vehicle theft attempt was reported in a parking area."
        )
    ) //i added test data if you want to like get rid of it get rid of it lmao

    // Report ID Counter, this counts the number of the report made already (local)
    private var reportCounter = 5

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        initializeDropdowns()
        initializeButtons()
        displayReports()
    }

    // Connect XML components to Kotlin variables. (Justine)
    //
    // TASK:
    // 1. Initialize all form sections.
    // 2. Initialize all input fields and dropdowns (spinner)
    // 3. Initialize all buttons and display components
    // 4. Use findViewById() with the correct XML ids, this is needed for the other steps
    private fun initializeViews() {
        // Example for this task is this, to initialize the views
        reportListSection = findViewById(R.id.reportListSection)
        reportFormSection = findViewById(R.id.reportFormSection)

        // add these, it's crashing without it probably because its a bunch of empty variables that is somehow needed maybe i have no clue how this works i make games not mobile apps TuT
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

    // The initializeDropdown has already been implemented for the form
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

    // Validate the current step if the fields are filled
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

    // Generate and submit the crime report (Cay)
    // TASK:
    // 1. Generate a unique report ID using reportCounter.
    // 2. Retrieve all entered form information:
    //    - Reporting Officer
    //    - Station
    //    - Category
    //    - Crime Level
    //    - Date
    //    - Time
    //    - Location
    //    - Description
    // 3. Create a CrimeReport object.
    // 4. Add the object to the reports list.
    // 5. Increment reportCounter.
    // 6. Display a Toast: "Crime report successful."
    // 7. Clear the form and refresh the report list.
    // 8. Return to the report list after submission.
    // 9. at the end of the function, do a visibility change where reportFormSection is View.Gone and reportListSection is View.Visible to navigate back to the list :)

    private fun submitReport() {
        val reportId = "CR-DEMO-" +
                reportCounter.toString().padStart(3, '0')

        val reportingOfficer = reportingOfficerInput.text.toString().trim()
        val station = stationSpinner.selectedItem.toString()
        val category = crimeCategorySpinner.selectedItem.toString()
        val level = incidentLevelSpinner.selectedItem.toString()
        val date = incidentDateInput.text.toString().trim()
        val time = incidentTimeInput.text.toString().trim()
        val location = crimeLocationInput.text.toString().trim()
        val description = descriptionInput.text.toString().trim()

        val newReport = CrimeReport(
            reportId = reportId,
            reportingOfficer = reportingOfficer,
            station = station,
            category = category,
            level = level,
            date = date,
            time = time,
            location = location,
            description = description
        )

        reports.add(newReport)
        reportCounter++

        Toast.makeText(
            this,
            "Crime report successful.",
            Toast.LENGTH_SHORT
        ).show()

        clearForm()
        displayReports()

        reportFormSection.visibility = View.GONE
        reportListSection.visibility = View.VISIBLE
    }


    // Display generated report cards (Raf HAHAHAHAHAHAH)
    // TASK:
    // 1. Display each submitted CrimeReport as a card.
    // 2. Initially show only:
    //    - Report ID
    //    - Incident Date
    //    - Incident Time
    // 3. Make each card clickable.
    // 4. On click, reveal the complete report details.
    // 5. On another click, hide the details again.
    // 6. Display multiple reports as separate cards.
    //
    // Use the existing reports list and reportContainer.

    // TIPS:
    // - Use LinearLayout to create each card.
    // - Use TextView to display the report information.
    // - Use View.GONE to initially hide the full details.
    // - Use View.VISIBLE to reveal the details when clicked.
    // - Use setOnClickListener() to handle card clicks.
    // - Use dp() for card padding and spacing.
    // - Get the report information from the existing
    //   reports list. Do not create another report list.

    // REQUIREMENTS:
    // 1. Clear the existing report cards before displaying the updated list.
    // 2. Loop through the reports list. Each item represents  one submitted CrimeReport.
    // 3. Create a card for every report.


    private fun displayReports() {
        reportContainer.removeAllViews()

        for (report in reports) {
            val card = LinearLayout(this).apply { // just a card with a bunch of text inside since we have layouts i dont think we ne- never mind i was about to say we dont ened to worry about mobile view and i realize this is a mobile app bruh
                orientation = LinearLayout.VERTICAL
                setPadding(dp(16), dp(16), dp(16), dp(16))

                background = android.graphics.drawable.GradientDrawable().apply {
                    setColor(Color.parseColor("#1E293B"))
                    cornerRadius = dp(16).toFloat()
                }
            }

            val cardParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT).apply {
                setMargins(0, 0, 0, dp(12))
            }

            val idText = TextView(this).apply {
                text = "Report ID: ${report.reportId}"
                textSize = 18f
                setTextColor(Color.WHITE)
            }

            val dateText = TextView(this).apply {
                text = "Incident Date: ${report.date}"
                textSize = 14f
                setTextColor(Color.parseColor("#CBD5E1"))
            }

            val timeText = TextView(this).apply {
                text = "Incident Time: ${report.time}"
                textSize = 14f
                setTextColor(Color.parseColor("#94A3B8"))
            }

            val details = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                visibility = View.GONE
            }

            val detailsText = TextView(this).apply {
                text = """
                    Reporting Officer: ${report.reportingOfficer}
                    Station: ${report.station}
                    Crime Category: ${report.category}
                    Crime Level: ${report.level}
                    Location: ${report.location}
                    Description: ${report.description}
                """.trimIndent()

                textSize = 14f
                setTextColor(Color.parseColor("#CBD5E1"))
                setPadding(0, dp(12), 0, 0)
            }

            details.addView(detailsText)

            card.addView(idText)
            card.addView(dateText)
            card.addView(timeText)
            card.addView(details)

            card.setOnClickListener {
                details.visibility =
                    if (details.visibility == View.GONE) {
                        View.VISIBLE
                    } else {
                        View.GONE
                    }
            }

            reportContainer.addView(card, cardParams)
        }
    }


    // Convert dp values into pixels, for extra info for your Raf, this converts dp into pixels so you can use this for consistent styling too //thanks gng
    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }


    // Clear form inputs after submission, pa review nito Cay gawa ni Tang, paano mo iimplement sa code, this is just a way to clear the sections
    private fun clearForm() {
        // Keep the  reporting officer for the sample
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
