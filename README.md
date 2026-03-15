# Spring Boot backend
## Documentation format
The API endpoint is structured as HTTP method + endpoint name, 
then the explanation of the endpoint, 
then the "Input" and "Output" JSON objects.
The JSON format is `key: type`.

The path variable format is `name: type`. The name is defined in the path inside curly braces.

## Database information

Product tables name and price columns are explicitly indexed. All IDs are indexed automatically due to them being primary keys.

## Endpoints
### Customers
### `POST /customers`
Creates a new customer

**Input**
```
{
    firstName: string;
    lastName: string;
    email: string;
    phone: string;
}
```

**Output**
```
{
    id: integer;
    firstName: string;
    lastName: string;
    email: string;
    phone: string;
}
```

### `GET /customers/{id}`
Find a customer by the given id.

**Input**

Customers ID is specified in the path variable.

`id: integer`

**Output**
```
{
    id: integer;
    firstName: string;
    lastName: string;
    email: string;
    phone: string;
}
```
or `null` if not found

*****

### Orders
### `POST /orders`
Creates a new order

**Input**
```
{
    customerId: integer;
    shippingAddressId: integer;
}
```

**Output**
```
{
    id: integer;
    customer: Customer;
    orderDate: string;
    deliveryDate: string | null;
    shippingAddress: Customeraddress;
    status: string;
    orderitems: OrderItem[];
}
```

### `GET /orders/{id}`
Find an order by the given id.

**Input**

Order ID is specified in the path variable.

`id: integer`

**Output**
```
{
    id: integer;
    customer: Customer;
    orderDate: string;
    deliveryDate: string | null;
    shippingAddress: Customeraddress;
    status: string;
    orderitems: OrderItem[];
}
```
or `null` if not found

*****

### Orderitems
### `POST /orderitem`
Adds a product to an existing order

**Input**
```
{
    orderId: integer;
    productId: integer;
    quantity: integer;
}
```

**Output**
```
{
    id: integer;
    order: Order;
    product: Product;
    quantity: integer;
    unitPrice: float;
}
```

*****

### Products
### `POST /products`
Creates a new product

**Input**
```
{
    name: string;
    description: string;
    price: float;
    stockQuantity: integer;
    categoryId: integer;
    supplierId: integer;
}
```

**Output**
```
{
    name: string;
    description: string;
    price: float;
    stockQuantity: integer;
    categoryId: Category;
    supplierId: Supplier;
}
```

### `GET /products/{searchterm}`
Finds products that match the given search term.

**Input**

The search term is specified in the path variable.

`searchterm: string`

**Output**
```
[
    {
        name: string;
        description: string;
        price: float;
        stockQuantity: integer;
        categoryId: Category;
        supplierId: Supplier;
    }, ...
]
```

### `GET /products/price/atleast/{price}`
Finds products where the price is at least the specified price.

**Input**

The price is specified in the path variable.

`price: float`

**Output**
```
[
    {
        name: string;
        description: string;
        price: float;
        stockQuantity: integer;
        categoryId: Category;
        supplierId: Supplier;
    }, ...
]
```

### `GET /products/price/atmost/{price}`
Finds products where the price is at most the specified price.

**Input**

The price is specified in the path variable.

`price: float`

**Output**
```
[
    {
        name: string;
        description: string;
        price: float;
        stockQuantity: integer;
        categoryId: Category;
        supplierId: Supplier;
    }, ...
]
```