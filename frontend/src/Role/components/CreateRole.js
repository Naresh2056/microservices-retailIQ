import axios from 'axios';
import { useState } from 'react';
import API from '../../api/apiConfig';

export default function CreateRole() {
    const [name, setName] = useState("");

    let save = (event) => {
        event.preventDefault();
        if (!name) { alert("Please enter a role name"); return; }
        const token = localStorage.getItem("token");
        axios.post(`${API.GATEWAY}/role/add`, { "name": name },{
            headers:{
                Authorization:`Bearer ${token}`
            }
        })
            .then(() => {
                alert("Role created successfully!");
                setName("");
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
            <h2>Create Role</h2>
            <form onSubmit={save}>
                <div className="mb-3">
                    <label className="form-label">Role Name</label>
                    <input
                        className="form-control"
                        placeholder="enter role name"
                        value={name}
                        onChange={(e) => setName(e.target.value)}
                    />
                </div>
                <button type="submit" className="btn btn-primary">Add Role</button>
            </form>
        </div>
    );
}