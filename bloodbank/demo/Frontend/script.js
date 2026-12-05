
const API = "http://localhost:3030/api/blood-units";

document.getElementById("bloodForm").addEventListener("submit", function(e) {
    e.preventDefault();
    saveBloodUnit();
});

async function getBloodUnits() {

    try {

        const response = await fetch(API);

        if (!response.ok) {
            throw new Error("Unable to fetch blood units");
        }

        const bloodUnits = await response.json();

        let rows = "";

        bloodUnits.forEach(blood => {

            rows += `
                <tr>
                    <td>${blood.bloodUnitId}</td>
                    <td>${blood.bloodGroup}</td>
                    <td>${blood.componentType}</td>
                    <td>${blood.donorName}</td>
                    <td>${blood.collectionDate}</td>
                    <td>${blood.expiryDate}</td>
                    <td>${blood.storageLocation}</td>
                    <td>${blood.unitQuantity}</td>
                    <td>
                        <button class="edit" onclick="editBloodUnit(${blood.bloodUnitId})">Edit</button>
                        <button class="delete" onclick="deleteBloodUnit(${blood.bloodUnitId})">Delete</button>
                    </td>
                </tr>
            `;

        });

        document.getElementById("bloodTable").innerHTML = rows;

    } catch (error) {

        showMessage(error.message);

    }
}

async function saveBloodUnit() {

    const id = document.getElementById("bloodUnitId").value;

    const blood = {

        bloodGroup: document.getElementById("bloodGroup").value,
        componentType: document.getElementById("componentType").value,
        donorName: document.getElementById("donorName").value,
        collectionDate: document.getElementById("collectionDate").value,
        expiryDate: document.getElementById("expiryDate").value,
        storageLocation: document.getElementById("storageLocation").value,
        unitQuantity: document.getElementById("unitQuantity").value

    };

    try {

        let response;

        if (id) {

            response = await fetch(API + "/" + id, {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(blood)
            });

        } else {

            response = await fetch(API, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(blood)
            });

        }

        if (!response.ok) {
            throw new Error("Blood unit operation failed");
        }

        showMessage(id ? "Blood Unit Updated Successfully" : "Blood Unit Added Successfully");

        document.getElementById("bloodForm").reset();
        document.getElementById("bloodUnitId").value = "";
        document.getElementById("submitBtn").innerText = "Add Blood Unit";

        getBloodUnits();

    } catch (error) {

        showMessage(error.message);

    }
}

async function editBloodUnit(id) {

    try {

        const response = await fetch(API + "/" + id);

        if (!response.ok) {
            throw new Error("Blood unit not found");
        }

        const blood = await response.json();

        document.getElementById("bloodUnitId").value = blood.bloodUnitId;
        document.getElementById("bloodGroup").value = blood.bloodGroup;
        document.getElementById("componentType").value = blood.componentType;
        document.getElementById("donorName").value = blood.donorName;
        document.getElementById("collectionDate").value = blood.collectionDate;
        document.getElementById("expiryDate").value = blood.expiryDate;
        document.getElementById("storageLocation").value = blood.storageLocation;
        document.getElementById("unitQuantity").value = blood.unitQuantity;

        document.getElementById("submitBtn").innerText = "Update Blood Unit";

    } catch (error) {

        showMessage(error.message);

    }
}

async function deleteBloodUnit(id) {

    if (!confirm("Are you sure you want to delete this blood unit?")) {
        return;
    }

    try {

        const response = await fetch(API + "/" + id, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete blood unit");
        }

        showMessage("Blood Unit Deleted Successfully");

        getBloodUnits();

    } catch (error) {

        showMessage(error.message);

    }
}

function showMessage(message) {

    document.getElementById("message").innerText = message;

}

getBloodUnits();
