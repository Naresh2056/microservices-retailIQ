import axios from 'axios';
import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import API from '../../api/apiConfig';

export default function UpdateProduct() {
    const { id } = useParams();
    const navigate = useNavigate();

    const [sku, setSku] = useState("");
    const [name, setName] = useState("");
    const [category, setCategory] = useState("");
    const [attributes, setAttributes] = useState("");

    useEffect(() => {
        const token = localStorage.getItem("token");
        axios.get(`${API.GATEWAY}/product/find/${id}`, {
            headers: {
                Authorization: `Bearer ${token}`
            }
        })
            .then((res) => {
                setSku(res.data.sku);
                setName(res.data.name);
                setCategory(res.data.category);
                setAttributes(res.data.attributes || "");
            })
            .catch((err) => {
                alert("Error loading product: " + err.message);
                navigate("/Product/findProduct");
            });
    }, [id]);

    let updateProduct = (event) => {
        event.preventDefault();

        let data = {
            "sku": sku,
            "name": name,
            "category": category,
            "attributes": attributes
        }

        const token = localStorage.getItem("token");
        axios.put(`${API.GATEWAY}/product/update/${id}`, data, {  // ← PUT not POST
            headers: {
                Authorization: `Bearer ${token}`
            }
        })
            .then(() => {
                alert("Product updated successfully!");
                navigate("/Product/findProduct");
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
            <h2 className="mb-4">Update Product</h2>
            <form onSubmit={updateProduct}>

                <div className="mb-3">
                    <label className="form-label">SKU</label>
                    <input
                        className="form-control"
                        placeholder="enter SKU"
                        value={sku}
                        onChange={(e) => setSku(e.target.value)}
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Name</label>
                    <input
                        className="form-control"
                        placeholder="enter product name"
                        value={name}
                        onChange={(e) => setName(e.target.value)}
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Category</label>
                    <input
                        className="form-control"
                        placeholder="enter category"
                        value={category}
                        onChange={(e) => setCategory(e.target.value)}
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Attributes</label>
                    <input
                        className="form-control"
                        placeholder="enter attributes"
                        value={attributes}
                        onChange={(e) => setAttributes(e.target.value)}
                    />
                </div>

                <button type="submit" className="btn btn-primary me-2">Update Product</button>
                <button type="button" className="btn btn-secondary"
                    onClick={() => navigate("/Product/findProduct")}>Cancel</button>
            </form>
        </div>
    );
}