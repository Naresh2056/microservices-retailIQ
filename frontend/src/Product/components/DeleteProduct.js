import axios from 'axios';
import { useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import API from '../../api/apiConfig';

export default function DeleteProduct() {
    const { id } = useParams();
    const navigate = useNavigate();

    useEffect(() => {
        const token = localStorage.getItem("token");
        axios.delete(`${API.GATEWAY}/product/delete/${id}`,{
            headers:{
                Authorization:`Bearer ${token}`
            }
        })
            .then((res) => {
                alert(res.data);
                navigate("/Product/findProduct");
            })
            .catch((err) => {
                if (err.response) {
                    alert("Error: " + err.response.status + " - " + JSON.stringify(err.response.data));
                } else {
                    alert("Network error: " + err.message);
                }
                navigate("/Product/findProduct");
            });
    }, [id]);

    return (
        <div className="container mt-4">
            <div className="alert alert-warning">Deleting Product...</div>
        </div>
    );
}