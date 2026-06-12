
import axios from "axios";
import { useState } from "react";
import API from '../../api/apiConfig';

export default function CreateUser() {

    const [name, setName] = useState("");
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [email, setEmail] = useState("");
    const [phone, setPhone] = useState("");
    const [role, setRole] = useState("");

    let saveUser = (event) => {
        event.preventDefault();

        if (!role) {
            alert("Please select a role");
            return;
        }

        let data = {
            "name": name,
            "username": username,
            "password": password,
            "email": email,
            "phone": phone,
            "role": role        // plain string, matches entity
        }

        const token = localStorage.getItem("token");

        axios.post(`${API.GATEWAY}/user/add`, data, {
            headers: {
                Authorization: `Bearer ${token}`
            }
        })
            .then(() => {
                alert("User created successfully!");
                setName("");
                setUsername("");
                setPassword("");
                setEmail("");
                setPhone("");
                setRole("");
            })
            .catch((err) => {
                if (err.response) {
                    alert("Error: " + err.response.status + " - " + JSON.stringify(err.response.data));
                } else {
                    alert("Network error: " + err.message);
                }
            });
    }

    return (
        <div className="container mt-4">
            <h2>Create User</h2>
            <form onSubmit={saveUser}>

                <div className="mb-3">
                    <label className="form-label">Name</label>
                    <input
                        placeholder="enter name"
                        value={name}
                        onChange={(e) => setName(e.target.value)}
                        className="form-control"
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Username</label>
                    <input
                        placeholder="enter username"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                        className="form-control"
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Password</label>
                    <input
                        type="password"
                        placeholder="enter password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        className="form-control"
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Email</label>
                    <input
                        placeholder="enter email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        className="form-control"
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Phone Number</label>
                    <input
                        placeholder="enter phone number"
                        value={phone}
                        onChange={(e) => setPhone(e.target.value)}
                        className="form-control"
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Role</label>
                    <select
                        className="form-select"
                        value={role}
                        onChange={(e) => setRole(e.target.value)}>
                        <option value="">Select Role</option>
                        <option value="ADMIN">Admin</option>
                        <option value="USER">User</option>
                        <option value="STORE_ASSOCIATE">Store Associate</option>
                        <option value="ECOMMERCE_MANAGER">Ecommerce Manager</option>
                        <option value="INVENTORY_PLANNER">Inventory Planner</option>
                        <option value="FULFILLMENT_MANAGER">Fulfillment Manager</option>
                        <option value="CUSTOMER_SERVICE_AGENT">Customer Service Agent</option>
                        <option value="MARKETING_MANAGER">Marketing Manager</option>
                    </select>
                </div>

                <button type="submit" className="btn btn-primary">Add User</button>
            </form>
        </div>
    );
}
