SELECT count(*) FROM products WHERE attributes @> '{"color": "black"}';
