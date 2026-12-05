
const API_URL = "http://localhost:9999/vehicles";

const form = document.getElementById("vehicleForm");
const table = document.getElementById("vehicleTable");

const courseId = document.getElementById("courseId");
const courseName = document.getElementById("courseName");
const vehicleCategory = document.getElementById("vehicleCategory");
const instructorName = document.getElementById("instructorName");
const durationDays = document.getElementById("durationDays");
const courseFee = document.getElementById("courseFee");
const numberOfSessions = document.getElementById("numberOfSessions");
const courseStatus = document.getElementById("courseStatus");

const submitBtn = document.getElementById("submitBtn");
const formTitle = document.getElementById("formTitle");

let editing = false;

// GET ALL VEHICLES
async function getAllVehicles() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch vehicles");
        }

        const vehicles = await response.json();

        table.innerHTML = "";

        if (vehicles.length === 0) {
            table.innerHTML = `
                <tr>
                    <td colspan="9">No courses found</td>
                </tr>`;
            return;
        }

        vehicles.forEach(vehicle => {
            const row = document.createElement("tr");

            const values = [
                vehicle.courseId,
                vehicle.courseName,
                vehicle.vehicleCategory,
                vehicle.instructorName,
                vehicle.durationDays,
                vehicle.courseFee,
                vehicle.numberOfSessions,
                vehicle.courseStatus
            ];

            values.forEach(value => {
                const cell = document.createElement("td");
                cell.textContent = value ?? "";
                row.appendChild(cell);
            });

            const actionCell = document.createElement("td");

            const editButton = document.createElement("button");
            editButton.textContent = "Edit";
            editButton.className = "edit-btn";
            editButton.addEventListener("click", () => {
                editVehicle(vehicle.courseId);
            });

            const deleteButton = document.createElement("button");
            deleteButton.textContent = "Delete";
            deleteButton.className = "delete-btn";
            deleteButton.addEventListener("click", () => {
                deleteVehicle(vehicle.courseId);
            });

            actionCell.appendChild(editButton);
            actionCell.appendChild(deleteButton);
            row.appendChild(actionCell);

            table.appendChild(row);
        });

    } catch (error) {
        alert(error.message);
    }
}

// ADD AND UPDATE VEHICLE
form.addEventListener("submit", async function(event) {
    event.preventDefault();

    const vehicle = {
        courseId: Number(courseId.value),
        courseName: courseName.value,
        vehicleCategory: vehicleCategory.value,
        instructorName: instructorName.value,
        durationDays: Number(durationDays.value),
        courseFee: Number(courseFee.value),
        numberOfSessions: Number(numberOfSessions.value),
        courseStatus: courseStatus.value
    };

    try {
        const url = editing
            ? `${API_URL}/${vehicle.courseId}`
            : API_URL;

        const method = editing ? "PUT" : "POST";

        const response = await fetch(url, {
            method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(vehicle)
        });

        if (!response.ok) {
            throw new Error("Failed to save vehicle");
        }

        alert(editing
            ? "Vehicle updated successfully!"
            : "Vehicle added successfully!");

        clearForm();
        getAllVehicles();

    } catch (error) {
        alert(error.message);
    }
});

// EDIT VEHICLE
async function editVehicle(id) {
    try {
        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Vehicle not found");
        }

        const vehicle = await response.json();

        courseId.value = vehicle.courseId;
        courseName.value = vehicle.courseName;
        vehicleCategory.value = vehicle.vehicleCategory;
        instructorName.value = vehicle.instructorName;
        durationDays.value = vehicle.durationDays;
        courseFee.value = vehicle.courseFee;
        numberOfSessions.value = vehicle.numberOfSessions;
        courseStatus.value = vehicle.courseStatus;

        courseId.readOnly = true;

        editing = true;
        formTitle.textContent = "Update Vehicle Course";
        submitBtn.textContent = "Update Course";

        window.scrollTo({
            top: 0,
            behavior: "smooth"
        });

    } catch (error) {
        alert(error.message);
    }
}

// DELETE VEHICLE
async function deleteVehicle(id) {
    const confirmDelete = confirm("Are you sure you want to delete this course?");

    if (!confirmDelete) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Failed to delete vehicle");
        }

        alert("Vehicle deleted successfully!");

        getAllVehicles();

        if (editing && Number(courseId.value) === id) {
            clearForm();
        }

    } catch (error) {
        alert(error.message);
    }
}

// CLEAR FORM
function clearForm() {
    form.reset();

    courseId.readOnly = false;

    editing = false;

    formTitle.textContent = "Add New Course";
    submitBtn.textContent = "Add Course";
}

// CLEAR BUTTON
document.getElementById("clearBtn").addEventListener("click", clearForm);

// LOAD VEHICLES WHEN PAGE OPENS
getAllVehicles();
