
2) Write a program to check for a salary value and display the output based on the salary 
range (use IF condition) 

->
DECLARE 
   v_salary NUMBER := 1000;
BEGIN

   IF v_salary > 100000 THEN
      DBMS_OUTPUT.PUT_LINE('Grade A');

   ELSIF v_salary BETWEEN 50000 AND 100000 THEN
      DBMS_OUTPUT.PUT_LINE('Grade B');

   ELSIF v_salary BETWEEN 25000 AND 50000 THEN
      DBMS_OUTPUT.PUT_LINE('Grade C');

   ELSIF v_salary BETWEEN 10000 AND 25000 THEN
      DBMS_OUTPUT.PUT_LINE('Grade D');

   ELSE
      DBMS_OUTPUT.PUT_LINE('Grade E');

   END IF;

END;
/