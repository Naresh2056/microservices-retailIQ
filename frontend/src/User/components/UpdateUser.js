import axios from 'axios';
import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import API from '../../api/apiConfig';

export default function UpdateUser() {
    const { id } = useParams();
    const navigate = useNavigate();
    const [name, setName] = useState("");
    const [email, setEmail] = useState("");
    const [phone, setPhone] = useState("");
    const [role, setRole] = useState("");

    useEffect(() => {
        axios.get(`${API.GATEWAY}/user/find/${id}`)
            .then((res) => {
                setName(res.data.name);
                setEmail(res.data.email);
                setPhone(res.data.phone);
                if (res.data.role) setRole(res.data.role);  // role is a plain string
            })
            .catch((err) => {
                alert("Error loading user: " + err.message);
                navigate("/User/findAllUser");
            });
    }, [id]);

    let updateUser = (event) => {
        event.preventDefault();
        if (!role) { alert("Please select a role"); return; }

        let data = {
            "name": name,
            "email": email,
            "phone": phone,
            "role": role        // plain string, matches entity
        }

        const token = localStorage.getItem("token");
        axios.put(`${API.GATEWAY}/user/update/${id}`, data, {  // ← /${id} added
            headers: {
                Authorization: `Bearer ${token}`
            }
        })
            .then(() => {
                alert("User updated successfully!");
                navigate("/User/findAllUser");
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
            <h2>Update User</h2>
            <form onSubmit={updateUser}>
                <div className="mb-3">
                    <label className="form-label">Name</label>
                    <input className="form-control" placeholder="enter name"
                        value={name} onChange={(e) => setName(e.target.value)} />
                </div>
                <div className="mb-3">
                    <label className="form-label">Email</label>
                    <input className="form-control" placeholder="enter email"
                        value={email} onChange={(e) => setEmail(e.target.value)} />
                </div>
                <div className="mb-3">
                    <label className="form-label">Phone Number</label>
                    <input className="form-control" placeholder="enter phone"
                        value={phone} onChange={(e) => setPhone(e.target.value)} />
                </div>
                <div className="mb-3">
                    <label className="form-label">Role</label>
                    <select className="form-select" value={role}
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
                <button type="submit" className="btn btn-primary me-2">Update User</button>
                <button type="button" className="btn btn-secondary"
                    onClick={() => navigate("/User/findAllUser")}>Cancel</button>
            </form>
        </div>
    );
}