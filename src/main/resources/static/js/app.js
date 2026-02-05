// ===== FORM SUBMIT HANDLER =====
function handleSubmit(form) {

    const inputs = form.querySelectorAll("input[required]");
    for (let input of inputs) {
        if (input.value.trim() === "") {
            alert("Please fill all fields");
            input.focus();
            return false; // ❌ stop submit
        }
    }

    // ✅ Validation passed → show loader
    const btn = form.querySelector("button[type='submit']");
    btn.innerHTML = "Processing...";
    btn.disabled = true;

    return true; // ✅ allow submit
}

// ===== SMOOTH PAGE LOAD =====
document.addEventListener("DOMContentLoaded", () => {
    document.body.classList.add("fade-in");
});
