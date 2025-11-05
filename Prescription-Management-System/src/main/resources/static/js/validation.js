// validation.js
function validatePrescriptionForm(formId) {
    const form = document.getElementById(formId);
    const prescriptionDate = form.querySelector("#prescriptionDate").value;
    const patientName = form.querySelector("#patientName").value.trim();
    const patientAge = form.querySelector("#patientAge").value;
    const patientGender = form.querySelector("#patientGender").value;
    const errorMessage = form.querySelector("#errorMessage");

    let errors = [];

    if(!prescriptionDate) errors.push("Prescription Date is required.");
    if(patientName === "") errors.push("Patient Name is required.");
    if(patientAge === "" || patientAge < 0 || patientAge > 120) errors.push("Patient Age must be between 0 and 120.");
    if(patientGender === "") errors.push("Patient Gender is required.");

    if(errors.length > 0){
        errorMessage.innerHTML = errors.join("<br>");
        return false; // prevent form submission
    }
    return true;
}

// Attach validation to form submit dynamically
function attachPrescriptionValidation(formId) {
    const form = document.getElementById(formId);
    form.addEventListener("submit", function(event) {
        if(!validatePrescriptionForm(formId)){
            event.preventDefault();
        }
    });
}
