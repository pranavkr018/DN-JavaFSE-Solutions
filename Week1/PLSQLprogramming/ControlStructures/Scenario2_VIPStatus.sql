DECLARE
BEGIN
    FOR customer_rec IN (SELECT customer_id FROM customers WHERE balance > 10000) LOOP
        UPDATE customers
        SET IsVIP = 'TRUE'
        WHERE customer_id = customer_rec.customer_id;
    END LOOP;
    COMMIT;
END;
/