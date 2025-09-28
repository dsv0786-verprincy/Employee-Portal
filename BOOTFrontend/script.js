document.addEventListener("DOMContentLoaded", function () {
    const apiUrl = "http://localhost:8080/api/employees";
    const tableBody = document.getElementById("tableBody");

    // Load all employees
    function loadEmployees() {
        fetch(apiUrl)
            .then(res => res.json())
            .then(data => {
                tableBody.innerHTML = "";
                data.forEach((emp, index) => {
                    const row = document.createElement("tr");
                    row.innerHTML = `
                        <td>${index + 1}</td>
                        <td>${emp.name}</td>
                        <td>${emp.age}</td>
                        <td>${emp.salary}</td>
                        <td>${emp.department}</td>
                        <td>${emp.email}</td>
                        <td>${emp.phone}</td>
                        <td>
                            <button class="delete-btn" onclick="deleteEmployee(${emp.id})">Delete</button>
                        </td>
                    `;
                    tableBody.appendChild(row);
                });
            })
            .catch(err => console.error("Error fetching employees:", err));
    }

    // Add new employee
    const addForm = document.getElementById("addEmployeeForm");
    addForm.addEventListener("submit", function (e) {
        e.preventDefault();

        const employee = {
            name: document.getElementById("name").value,
            age: parseInt(document.getElementById("age").value),
            salary: parseFloat(document.getElementById("salary").value),
            department: document.getElementById("department").value,
            email: document.getElementById("email").value,
            phone: document.getElementById("phone").value
        };

        fetch(apiUrl, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(employee)
        })
        .then(res => res.json())
        .then(() => {
            addForm.reset();
            loadEmployees();
        })
        .catch(err => console.error("Error adding employee:", err));
    });

    // Delete employee
    window.deleteEmployee = function(id) {
        fetch(`${apiUrl}/${id}`, { method: "DELETE" })
            .then(() => loadEmployees())
            .catch(err => console.error("Error deleting employee:", err));
    }

    // Initial load
    loadEmployees();
});
