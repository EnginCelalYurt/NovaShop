import { useEffect, useState } from "react";

function ProductList() {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetch("http://localhost:8080/api/products")
      .then((res) => {
        if (!res.ok) {
          throw new Error("Network response was not ok");
        }
        return res.json();
      })
      .then((data) => {
        setProducts(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error(err);
        setError("Ürünler yüklenirken bir hata oluştu");
        setLoading(false);
      });
  }, []);

  if (loading) return <p>Yükleniyor...</p>;
  if (error) return <p>{error}</p>;

  return (
    <div className="container mt-4">
      <h1 className="mb-4">Ürünler</h1>
      <div className="row">
        {products.length === 0 && <p>Henüz ürün yok.</p>}

        {products.map((p) => (
          <div key={p.id} className="col-md-4 mb-3">
            <div className="card h-100">
              {p.imageUrl && (
                <img
                  src={p.imageUrl}
                  className="card-img-top"
                  alt={p.name}
                />
              )}
              <div className="card-body d-flex flex-column">
                <h5 className="card-title">{p.name}</h5>
                <p className="card-text flex-grow-1">
                  {p.description}
                </p>
                <p className="fw-bold">{p.price} ₺</p>
                <button className="btn btn-primary mt-auto">
                  Sepete Ekle
                </button>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}

export default ProductList;
