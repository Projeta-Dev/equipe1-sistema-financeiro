CREATE TYPE "user_role" AS ENUM (
  'ADULT',
  'CHILD'
);

CREATE TABLE "users" (
  "user_id" serial NOT NULL,
  "name" varchar NOT NULL,
  "email" varchar NOT NULL,
  "password_hash" varchar NOT NULL,
  "role" user_role NOT NULL DEFAULT 'ADULT',
  "parent_id" serial NOT NULL,
  PRIMARY KEY ("user_id", "parent_id")
);

CREATE TABLE "categories" (
  "category_id" serial PRIMARY KEY NOT NULL,
  "name" varchar NOT NULL,
  "type" varchar NOT NULL,
  "user_id" integer NOT NULL,
  "parent_id" integer NOT NULL
);

CREATE TABLE "accounts" (
  "account_id" serial PRIMARY KEY NOT NULL,
  "name" varchar NOT NULL,
  "type" varchar NOT NULL,
  "initial_balance" decimal(10,2) NOT NULL,
  "user_id" integer NOT NULL,
  "parent_id" integer NOT NULL
);

CREATE TABLE "transactions" (
  "transaction_id" serial PRIMARY KEY NOT NULL,
  "type" varchar NOT NULL,
  "amount" decimal(10,2) NOT NULL,
  "transaction_date" timestamptz NOT NULL,
  "description" varchar NOT NULL,
  "account_id" integer NOT NULL,
  "category_id" integer NOT NULL,
  "user_id" integer NOT NULL,
  "parent_id" integer NOT NULL
);

CREATE TABLE "budgets" (
  "budget_id" serial PRIMARY KEY NOT NULL,
  "limit_amount" decimal(10,2) NOT NULL,
  "reference_month" timestamptz NOT NULL,
  "category_id" integer NOT NULL,
  "user_id" integer NOT NULL,
  "parent_id" integer NOT NULL
);

CREATE TABLE "goals" (
  "goal_id" serial PRIMARY KEY NOT NULL,
  "target_amount" decimal(10,2) NOT NULL,
  "saved_amount" decimal(10,2) NOT NULL,
  "deadline" timestamptz NOT NULL,
  "name" varchar NOT NULL,
  "user_id" integer NOT NULL,
  "parent_id" integer NOT NULL
);

CREATE TABLE "recurrences" (
  "goal_id" serial PRIMARY KEY NOT NULL,
  "amount" decimal(10,2) NOT NULL,
  "saved_amount" decimal(10,2) NOT NULL,
  "start_date" timestamptz NOT NULL,
  "type" varchar NOT NULL,
  "description" varchar NOT NULL,
  "frequency" numeric NOT NULL,
  "end_date" timestamptz NOT NULL,
  "next_date" timestamptz NOT NULL,
  "active" boolean NOT NULL DEFAULT true,
  "account_id" integer NOT NULL,
  "category_id" integer NOT NULL,
  "user_id" integer NOT NULL,
  "parent_id" integer NOT NULL
);

CREATE TABLE "bills" (
  "bill_id" serial PRIMARY KEY NOT NULL,
  "amount" decimal(10,2) NOT NULL,
  "deadline" timestamptz NOT NULL,
  "description" varchar NOT NULL,
  "due_date" timestamptz NOT NULL,
  "paid" decimal(10,2) NOT NULL,
  "paid_on" boolean NOT NULL DEFAULT true,
  "user_id" integer NOT NULL,
  "parent_id" integer NOT NULL,
  "category_id" integer NOT NULL,
  "transaction_id" integer UNIQUE NOT NULL
);

CREATE TABLE "allowances" (
  "allowance_id" serial PRIMARY KEY NOT NULL,
  "amount" decimal(10,2) NOT NULL,
  "next_payment_date" timestamptz NOT NULL,
  "active" boolean NOT NULL DEFAULT true,
  "frequency" numeric,
  "user_id" integer NOT NULL,
  "parent_id" integer NOT NULL
);

CREATE TABLE "financial_tasks" (
  "financial_task_id" serial PRIMARY KEY NOT NULL,
  "due_date" timestamptz NOT NULL,
  "done" boolean NOT NULL DEFAULT true,
  "frequency" numeric,
  "title" varchar NOT NULL,
  "notes" varchar NOT NULL,
  "user_id" integer NOT NULL,
  "parent_id" integer NOT NULL
);

CREATE TABLE "alerts" (
  "alert_id" serial PRIMARY KEY NOT NULL,
  "read_at" timestamptz NOT NULL,
  "type" varchar NOT NULL DEFAULT true,
  "message" varchar NOT NULL DEFAULT true,
  "user_id" integer NOT NULL,
  "budget_id" integer NOT NULL
);

ALTER TABLE "accounts" ADD CONSTRAINT "accounts_users_fk" FOREIGN KEY ("user_id", "parent_id") REFERENCES "users" ("user_id", "parent_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "categories" ADD CONSTRAINT "categories_users_fk" FOREIGN KEY ("user_id", "parent_id") REFERENCES "users" ("user_id", "parent_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "transactions" ADD CONSTRAINT "transactions_users_fk" FOREIGN KEY ("user_id", "parent_id") REFERENCES "users" ("user_id", "parent_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "budgets" ADD CONSTRAINT "budgets_users_fk" FOREIGN KEY ("user_id", "parent_id") REFERENCES "users" ("user_id", "parent_id") ON DELETE SET NULL ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "goals" ADD CONSTRAINT "goals_users_fk" FOREIGN KEY ("user_id", "parent_id") REFERENCES "users" ("user_id", "parent_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "recurrences" ADD CONSTRAINT "recurrences_users_fk" FOREIGN KEY ("user_id", "parent_id") REFERENCES "users" ("user_id", "parent_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "bills" ADD CONSTRAINT "bills_users_fk" FOREIGN KEY ("user_id", "parent_id") REFERENCES "users" ("user_id", "parent_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "allowances" ADD CONSTRAINT "allowances_users_fk" FOREIGN KEY ("user_id", "parent_id") REFERENCES "users" ("user_id", "parent_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "financial_tasks" ADD CONSTRAINT "financial_tasks_users_fk" FOREIGN KEY ("user_id", "parent_id") REFERENCES "users" ("user_id", "parent_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "transactions" ADD CONSTRAINT "transactions_accounts_fk" FOREIGN KEY ("account_id") REFERENCES "accounts" ("account_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "recurrences" ADD CONSTRAINT "recurrences_accounts_fk" FOREIGN KEY ("account_id") REFERENCES "accounts" ("account_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "transactions" ADD CONSTRAINT "transactions_categories_fk" FOREIGN KEY ("category_id") REFERENCES "categories" ("category_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "budgets" ADD CONSTRAINT "budgets_categories_fk" FOREIGN KEY ("category_id") REFERENCES "categories" ("category_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "recurrences" ADD CONSTRAINT "recurrences_categories_fk" FOREIGN KEY ("category_id") REFERENCES "categories" ("category_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "bills" ADD CONSTRAINT "bills_categories_fk" FOREIGN KEY ("category_id") REFERENCES "categories" ("category_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "transactions" ADD CONSTRAINT "bills_transactions_fk" FOREIGN KEY ("transaction_id") REFERENCES "bills" ("transaction_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "alerts" ADD CONSTRAINT "alerts_budgets_fk" FOREIGN KEY ("budget_id") REFERENCES "budgets" ("budget_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "alerts" ADD CONSTRAINT "alerts_users_fk" FOREIGN KEY ("user_id") REFERENCES "users" ("user_id") ON DELETE RESTRICT ON UPDATE CASCADE DEFERRABLE INITIALLY IMMEDIATE;
