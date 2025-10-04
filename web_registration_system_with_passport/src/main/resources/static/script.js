document.addEventListener("DOMContentLoaded", function () {
    const passportInput = document.getElementById("passportImage");
    const previewImage = document.getElementById("previewImage");

    if (passportInput && previewImage) {
        passportInput.addEventListener("change", function () {
            const file = this.files[0];
            if (file) {
                const reader = new FileReader();

                reader.onload = function (e) {
                    previewImage.src = e.target.result;
                    previewImage.style.display = "block";
                };

                reader.readAsDataURL(file);
            } else {
                previewImage.style.display = "none";
                previewImage.src = "#";
            }
        });
    }
});
document.addEventListener('DOMContentLoaded', () => {
    const fileInput = document.getElementById('passportImage');
    const selectImageBtn = document.getElementById('selectImageBtn');

    selectImageBtn.addEventListener('click', () => {
        fileInput.click();
    });

    // (Optional) Your existing image preview logic here...
});
