CREATE TABLE payment_methods (
    payment_method_id SERIAL PRIMARY KEY,
    user_id           INTEGER NOT NULL,
    method_type       TEXT NOT NULL CHECK (method_type IN ('credit_card', 'bank_account'))
);

CREATE TABLE credit_cards (
    payment_method_id INTEGER PRIMARY KEY REFERENCES payment_methods(payment_method_id) ON DELETE CASCADE,
    last4             TEXT NOT NULL,
    expires_on        DATE NOT NULL
);

CREATE TABLE bank_accounts (
    payment_method_id INTEGER PRIMARY KEY REFERENCES payment_methods(payment_method_id) ON DELETE CASCADE,
    account_last4     TEXT NOT NULL,
    routing_number    TEXT NOT NULL
);
