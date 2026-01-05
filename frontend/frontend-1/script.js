let timer;
let totalSeconds = 25 * 60;
let isRunning = false;
let sessionsCompleted = 0;

const timeDisplay = document.getElementById("time-display");
const startBtn = document.getElementById("start-btn");
const pauseBtn = document.getElementById("pause-btn");
const resetBtn = document.getElementById("reset-btn");
const setTimerBtn = document.getElementById("set-timer-btn");
const minutesInput = document.getElementById("minutes-input");
const sessionsCount = document.getElementById("sessions-count");
function updateDisplay() {
    let minutes = Math.floor(totalSeconds / 60);
    let seconds = totalSeconds % 60;

    let formattedTime =
        String(minutes).padStart(2, "0") + ":" +
        String(seconds).padStart(2, "0");

    timeDisplay.textContent = formattedTime;
}

updateDisplay();
startBtn.addEventListener("click", () => {
    if (isRunning) return;

    isRunning = true;

    timer = setInterval(() => {
        if (totalSeconds > 0) {
            totalSeconds--;
            updateDisplay();
        } else {
            clearInterval(timer);
            isRunning = false;
            alert("Session Complete!");

            sessionsCompleted++;
            sessionsCount.textContent = sessionsCompleted;

            resetTimer();
        }
    }, 1000);
});
pauseBtn.addEventListener("click", () => {
    clearInterval(timer);
    isRunning = false;
});

resetBtn.addEventListener("click", () => {
    resetTimer();
});

function resetTimer() {
    clearInterval(timer);
    isRunning = false;
    totalSeconds = 25 * 60;
    updateDisplay();
}
setTimerBtn.addEventListener("click", () => {
    let minutes = Number(minutesInput.value);

    if (minutes < 1 || minutes > 60 || isNaN(minutes)) {
        alert("Please enter a number between 1 and 60");
        return;
    }

    clearInterval(timer);
    isRunning = false;

    totalSeconds = minutes * 60;
    updateDisplay();
});
