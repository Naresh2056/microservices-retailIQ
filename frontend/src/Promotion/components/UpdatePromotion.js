import axios from 'axios';
import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import API from '../../api/apiConfig';

export default function UpdatePromotion() {
    const { id } = useParams();
    const navigate = useNavigate();
    const [name, setName] = useState("");
    const [rules, setRules] = useState("");
    const [validity, setValidity] = useState("");
    const [promotionTypeId, setPromotionTypeId] = useState("");
    const [promotionTypes, setPromotionTypes] = useState([]);

    const token = localStorage.getItem("token");
    const headers = { Authorization: `Bearer ${token}` };

    useEffect(() => {
        axios.get(`${API.GATEWAY}/promotionType/fetchAll`, { headers })
            .then((res) => setPromotionTypes(res.data))
            .catch((err) => alert("Error loading promotion types: " + err.message));
    }, []);

    useEffect(() => {
        axios.get(`${API.GATEWAY}/promotion/find/${id}`, { headers })
            .then((res) => {
                setName(res.data.name);
                setRules(res.data.rules);
                setValidity(res.data.validity);
                setPromotionTypeId(res.data.promotionTypeId ?
                    String(res.data.promotionTypeId) : "");  // ← flat field not object
            })
            .catch((err) => {
                alert("Error loading promotion: " + err.message);
                navigate("/Promotion/findPromotion");
            });
    }, [id]);

    let update = (event) => {
        event.preventDefault();
        if (!promotionTypeId) { alert("Please select a promotion type"); return; }

        let data = {
            "name": name,
            "rules": rules,
            "validity": validity,
            "promotionTypeId": Number(promotionTypeId)  // ← flat field not object
        }

        axios.put(`${API.GATEWAY}/promotion/update/${id}`, data, { headers })  // ← /${id} added
            .then(() => {
                alert("Promotion updated successfully!");
                navigate("/Promotion/findPromotion");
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
            <h2 className="mb-4">Update Promotion</h2>
            <form onSubmit={update}>
                <div className="mb-3">
                    <label className="form-label">Name</label>
                    <input className="form-control" placeholder="enter promotion name"
                        value={name} onChange={(e) => setName(e.target.value)} />
                </div>
                <div className="mb-3">
                    <label className="form-label">Rules</label>
                    <input className="form-control" placeholder="enter rules"
                        value={rules} onChange={(e) => setRules(e.target.value)} />
                </div>
                <div className="mb-3">
                    <label className="form-label">Validity</label>
                    <input className="form-control" placeholder="e.g. 2026-01-01 to 2026-12-31"
                        value={validity} onChange={(e) => setValidity(e.target.value)} />
                </div>
                <div className="mb-3">
                    <label className="form-label">Promotion Type</label>
                    <select className="form-select" value={promotionTypeId}
                        onChange={(e) => setPromotionTypeId(e.target.value)}>
                        <option value="">Select Promotion Type</option>
                        {promotionTypes.map((t) => (
                            <option key={t.promotionTypeId} value={t.promotionTypeId}>
                                {t.name}
                            </option>
                        ))}
                    </select>
                </div>
                <button type="submit" className="btn btn-primary me-2">Update Promotion</button>
                <button type="button" className="btn btn-secondary"
                    onClick={() => navigate("/Promotion/findPromotion")}>Cancel</button>
            </form>
        </div>
    );
}