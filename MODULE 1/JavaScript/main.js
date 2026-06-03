// 1. Basics
console.log("Welcome to the Community Portal");

window.onload = () => {
    alert("Page Fully Loaded");
};

// 2. Data Types
const eventName = "Music Fest";
const eventDate = "2026-06-10";
let seats = 5;

console.log(`Event: ${eventName}, Date: ${eventDate}, Seats: ${seats}`);

// 3. Events Data
let events = [
    { name: "Music Fest", category: "Music", seats: 5, date: "2026-06-10" },
    { name: "Baking Workshop", category: "Workshop", seats: 2, date: "2026-06-15" },
    { name: "Old Event", category: "Music", seats: 0, date: "2024-01-01" }
];

// 4. Functions
function addEvent(event) {
    events.push(event);
}

function registerUser(eventName) {
    try {
        let event = events.find(e => e.name === eventName);
        if (!event || event.seats <= 0) throw "No seats available";
        event.seats--;
        renderEvents(events);
    } catch (err) {
        alert(err);
    }
}

// Closure
function registrationTracker(category) {
    let count = 0;
    return function () {
        count++;
        console.log(`${category} registrations: ${count}`);
    };
}
const trackMusic = registrationTracker("Music");

// 5. Class
class Event {
    constructor(name, category, seats) {
        this.name = name;
        this.category = category;
        this.seats = seats;
    }

    checkAvailability() {
        return this.seats > 0;
    }
}

// Object.entries
console.log(Object.entries(events[0]));

// 6. Array Methods
events.push({ name: "Dance Show", category: "Music", seats: 10 });

let musicEvents = events.filter(e => e.category === "Music");

let formatted = events.map(e => `Workshop on ${e.name}`);
console.log(formatted);

// 7. DOM Rendering
const container = document.querySelector("#eventsContainer");

function renderEvents(eventList) {
    container.innerHTML = "";

    eventList.forEach(event => {
        if (event.seats <= 0 || new Date(event.date) < new Date()) return;

        let div = document.createElement("div");
        div.className = "eventCard";

        div.innerHTML = `
            <h3>${event.name}</h3>
            <p>Category: ${event.category}</p>
            <p>Seats: ${event.seats}</p>
            <button onclick="registerUser('${event.name}')">Register</button>
        `;

        container.appendChild(div);
    });
}

renderEvents(events);

// 8. Event Handling
document.querySelector("#categoryFilter").onchange = function () {
    let value = this.value;
    let filtered = value === "all" ? events : events.filter(e => e.category === value);
    renderEvents(filtered);
};

document.querySelector("#searchBox").addEventListener("keydown", function () {
    let text = this.value.toLowerCase();
    let filtered = events.filter(e => e.name.toLowerCase().includes(text));
    renderEvents(filtered);
});

// 9. Async JS
function fetchEvents() {
    return new Promise((resolve) => {
        setTimeout(() => {
            resolve(events);
        }, 1000);
    });
}

fetchEvents()
    .then(data => console.log("Fetched:", data))
    .catch(err => console.log(err));

// Async/Await
async function loadEvents() {
    let data = await fetchEvents();
    console.log("Async Loaded:", data);
}
loadEvents();

// 10. Modern JS
function showEvent({ name, category }) {
    console.log(name, category);
}

let clone = [...events];

// 11. Form Handling
document.querySelector("#registerForm").addEventListener("submit", function (e) {
    e.preventDefault();

    let name = this.elements["name"].value;
    let email = this.elements["email"].value;

    if (!name || !email) {
        alert("Fill all fields");
        return;
    }

    console.log("Form Data:", name, email);
});

// 12. Fetch POST
function sendData(data) {
    setTimeout(() => {
        fetch("https://jsonplaceholder.typicode.com/posts", {
            method: "POST",
            body: JSON.stringify(data),
            headers: { "Content-Type": "application/json" }
        })
            .then(res => res.json())
            .then(res => alert("Success"))
            .catch(() => alert("Failed"));
    }, 1000);
}

// 13. Debugging
console.log("Debug: Script Loaded");

// 14. jQuery (only if added)
$(document).ready(function () {
    $("#registerBtn").click(function () {
        $(".eventCard").fadeOut().fadeIn();
    });
});