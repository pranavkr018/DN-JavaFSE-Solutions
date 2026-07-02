SET SERVEROUTPUT ON;

DECLARE
BEGIN
    FOR loan_rec IN (SELECT customer_id, loan_id, due_date FROM loans WHERE due_date BETWEEN SYSDATE AND SYSDATE + 30) LOOP
        DBMS_OUTPUT.PUT_LINE('Reminder: Customer ID ' || loan_rec.customer_id || ' has Loan ID ' || loan_rec.loan_id || ' due on ' || loan_rec.due_date);
    END LOOP;
END;
/