installed the redis in my syatem. run the redis cli.
created the products database in the postgreSQL database in the DBeaver.

run the below query:= in the postgreSQL editor:
CREATE TABLE IF NOT EXISTS products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price NUMERIC(12,2) NOT NULL,
    stock INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

run the below query:= in the postgreSQL editor:

INSERT INTO products
(name, category, price, stock, created_at)
SELECT
    'Product ' || i,
    CASE
        WHEN i % 4 = 0 THEN 'Electronics'
        WHEN i % 4 = 1 THEN 'Fashion'
        WHEN i % 4 = 2 THEN 'Books'
        ELSE 'Home'
    END,
    (100 + (i % 100000))::numeric(12,2),
    (i % 500),
    NOW() - (i % 365) * INTERVAL '1 day'
FROM generate_series(1, 1000000) AS s(i);

then run the springboot application....till now we havent write any code related to caching or redis..its normal fetching.
    (i % 500),
    NOW() - (i % 365) * INTERVAL '1 day'
FROM generate_series(1, 1000000) AS s(i);

till now which we have done its the manual approach to cache the data in the redis.
Now we will see the annotations approach.

AS we can see we have reduced to code to
//get the product by id
@Cacheable(value="products",key="#id")
    public ProductResponse getProductById(Long id){
    var product= productRepo.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
    var productResponse= ProductResponse.from(product);
    return productResponse;
}

now hit the url after runing the application(swagger api)
http://localhost:8081/swagger-ui.html

hitting the http://localhost:8081/api/v1/products/1, we are getting 
Hibernate:
select
p1_0.id,
p1_0.category,
p1_0.created_at,
p1_0.name,
p1_0.price,
p1_0.stock
from
products p1_0
where
p1_0.id=?

but in second time we didnt get query as we get the data from the cache not from the database.

we get the below from the redis 
127.0.0.1:6379> KEYS *
1) "products::1"