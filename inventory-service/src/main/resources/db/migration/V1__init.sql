-- V1: master data for inventory-service
-- Flyway runs this file once, in order, and records it in the flyway_schema_history table.
-- Never edit this file after it has run. To change the schema, add V2__..., V3__...

-- Warehouses / inventory organizations (Oracle: Inventory Organization, e.g. "MUM1")
CREATE TABLE organizations (
    id          BIGSERIAL    PRIMARY KEY,               -- auto-increment id (1, 2, 3...)
    code        VARCHAR(10)  NOT NULL UNIQUE,           -- business key, e.g. MUM1; UNIQUE also creates an index
    name        VARCHAR(100) NOT NULL,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now()     -- TIMESTAMPTZ stores the time zone safely
);

-- Storage areas inside a warehouse (Oracle: Subinventory, e.g. STORES, RETURNS)
CREATE TABLE subinventories (
    id               BIGSERIAL    PRIMARY KEY,
    organization_id  BIGINT       NOT NULL REFERENCES organizations(id),  -- foreign key: must be a real warehouse
    code             VARCHAR(10)  NOT NULL,
    description      VARCHAR(255),
    created_at       TIMESTAMPTZ  NOT NULL DEFAULT now(),
    -- The same code (e.g. STORES) can exist in many warehouses, but only once per warehouse.
    -- This composite unique constraint also creates an index on (organization_id, code),
    -- which makes "find subinventory X in warehouse Y" fast.
    CONSTRAINT uq_subinventory_org_code UNIQUE (organization_id, code)
);

-- Products (Oracle: Item, e.g. LAPTOP-001)
CREATE TABLE items (
    id           BIGSERIAL    PRIMARY KEY,
    item_number  VARCHAR(40)  NOT NULL UNIQUE,          -- business key, e.g. LAPTOP-001
    description  VARCHAR(255),
    uom          VARCHAR(10)  NOT NULL DEFAULT 'EA',    -- unit of measure: EA (each), BOX, KG...
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT now()
);
