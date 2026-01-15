function updateClock() {
    const now = new Date();

    var hours = now.getHours();
    var minutes = now.getMinutes();
    var ampm = "AM";

    if (hours >= 12) {
        ampm = "PM";
        if (hours > 12) hours -= 12;
    }

    if (hours === 0) hours = 12;

    hours = hours < 10 ? "0" + hours : hours;
    minutes = minutes < 10 ? "0" + minutes : minutes;

    document.getElementById("hours").innerText = hours;
    document.getElementById("minutes").innerText = minutes;
    document.getElementById("ampm").innerText = ampm;
}

setInterval(updateClock, 1000);
updateClock();
