
const API = "http://localhost:4040/api/customers";

document.getElementById("customerForm").addEventListener("submit", function(e) {
    e.preventDefault();
    saveCustomer();
});

async function getCustomers() {
    try {
        const response = await fetch(API);

        if (!response.ok) {
            throw new Error("Unable to fetch customers");
        }

        const customers = await response.json();

        let rows = "";

        customers.forEach(customer => {
            rows += `
                <tr>
                    <td>${customer.customerId}</td>
                    <td>${customer.customerName}</td>
                    <td>${customer.email}</td>
                    <td>${customer.phone}</td>
                    <td>${customer.city}</td>
                    <td>${customer.address}</td>
                    <td>${customer.customerType}</td>
                    <td>
                        <button class="edit" onclick="editCustomer(${customer.customerId})">Edit</button>
                        <button class="delete" onclick="deleteCustomer(${customer.customerId})">Delete</button>
                    </td>
                </tr>
            `;
        });

        document.getElementById("customerTable").innerHTML = rows;

    } catch (error) {
        showMessage(error.message);
    }
}

async function saveCustomer() {

    const id = document.getElementById("customerId").value;

    const customer = {
        customerName: document.getElementById("customerName").value,
        email: document.getElementById("email").value,
        phone: document.getElementById("phone").value,
        city: document.getElementById("city").value,
        address: document.getElementById("address").value,
        customerType: document.getElementById("customerType").value
    };

    try {
        let response;

        if (id) {
            response = await fetch(API + "/" + id, {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(customer)
            });
        } else {
            response = await fetch(API, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(customer)
            });
        }

        if (!response.ok) {
            throw new Error("Customer operation failed");
        }

        showMessage(id ? "Customer Updated Successfully" : "Customer Added Successfully");

        document.getElementById("customerForm").reset();
        document.getElementById("customerId").value = "";
        document.getElementById("submitBtn").innerText = "Add Customer";

        getCustomers();

    } catch (error) {
        showMessage(error.message);
    }
}

async function editCustomer(id) {

    try {
        const response = await fetch(API + "/" + id);

        if (!response.ok) {
            throw new Error("Customer not found");
        }

        const customer = await response.json();

        document.getElementById("customerId").value = customer.customerId;
        document.getElementById("customerName").value = customer.customerName;
        document.getElementById("email").value = customer.email;
        document.getElementById("phone").value = customer.phone;
        document.getElementById("city").value = customer.city;
        document.getElementById("address").value = customer.address;
        document.getElementById("customerType").value = customer.customerType;

        document.getElementById("submitBtn").innerText = "Update Customer";

    } catch (error) {
        showMessage(error.message);
    }
}

async function deleteCustomer(id) {

    if (!confirm("Are you sure you want to delete this customer?")) {
        return;
    }

    try {
        const response = await fetch(API + "/" + id, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete customer");
        }

        showMessage("Customer Deleted Successfully");

        getCustomers();

    } catch (error) {
        showMessage(error.message);
    }
}

function showMessage(message) {
    document.getElementById("message").innerText = message;
}

getCustomers();
