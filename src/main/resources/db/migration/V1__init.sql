CREATE TABLE customers (
                           id          UUID PRIMARY KEY,
                           name        VARCHAR(100) NOT NULL,
                           email       VARCHAR(150) NOT NULL UNIQUE,
                           created_at  TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE accounts (
                          id             UUID PRIMARY KEY,
                          customer_id    UUID NOT NULL REFERENCES customers(id),
                          account_number VARCHAR(20) NOT NULL UNIQUE,
                          currency       CHAR(3) NOT NULL,
                          balance        NUMERIC(19,4) NOT NULL DEFAULT 0,
                          status         VARCHAR(20) NOT NULL,
                          version        BIGINT NOT NULL DEFAULT 0,
                          created_at     TIMESTAMP NOT NULL DEFAULT now(),
                          CONSTRAINT balance_non_negative CHECK (balance >= 0)
);

CREATE TABLE transactions (
                              id               UUID PRIMARY KEY,
                              idempotency_key  VARCHAR(100) NOT NULL UNIQUE,
                              type             VARCHAR(20) NOT NULL,
                              status           VARCHAR(20) NOT NULL,
                              created_at       TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE ledger_entries (
                                id             UUID PRIMARY KEY,
                                transaction_id UUID NOT NULL REFERENCES transactions(id),
                                account_id     UUID NOT NULL REFERENCES accounts(id),
                                direction      VARCHAR(6) NOT NULL,
                                amount         NUMERIC(19,4) NOT NULL CHECK (amount > 0),
                                created_at     TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX idx_ledger_account ON ledger_entries(account_id, created_at DESC);