
    document.addEventListener('DOMContentLoaded', function() {
    const photoInput = document.getElementById('photoInput');
    const profilePhotoLabel = document.querySelector('.profile-photo');

    if (photoInput && profilePhotoLabel) {
    photoInput.addEventListener('change', function(event) {  //cand selectez un fisier se declanseaza evenimentul change
    const file = event.target.files[0]; //imi ia primul fisier selectat dar na oricum am voie doar unul

    if (file) {
    if (file.type.startsWith('image/')) {
    const reader = new FileReader(); //citesc continutul fisierului

    reader.onload = function(e) { //cand fisierul e incarcat se declacseaza acest eveniment
    let img = profilePhotoLabel.querySelector('img');
    const placeholder = profilePhotoLabel.querySelector('.profile-photo-placeholder');

    if (placeholder) {
    placeholder.remove();
}

    if (!img) {
    img = document.createElement('img');
    img.alt = 'Profile Photo';
    profilePhotoLabel.insertBefore(img, profilePhotoLabel.firstChild); //inserez imaginea inaintea span-ului cu clasa photo-overlay ala cu +
}

    img.src = e.target.result; //am setat src-ul imaginii cu continutul fisierului citit de filereader
};

    reader.readAsDataURL(file); // citeste fisierul , il face in format base64 si dupa se apeleaza functia onload
} else {
    alert('Please select a valid image file.');
    photoInput.value = '';
}
}
});
}
});
