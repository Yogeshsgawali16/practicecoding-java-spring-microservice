1) Write a program to declare 3 variables with datatype as below and display their values. 
 Number 
 Varchar 
 Date 

-> DECLARE 

id number :=101;
name varchar2(20) := 'Yogesh';
v_date  DATE := TO_DATE('10-11-2023', 'DD-MM-YYYY');
total number;
Begin



DBMS_OUTPUT.put_line('Id ' || id);
DBMS_OUTPUT.put_line('Id ' || v_date);
DBMS_OUTPUT.put_line('Id ' || name);

end;
/

