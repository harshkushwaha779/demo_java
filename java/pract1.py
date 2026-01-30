#WAP to check if a number entered  by the user is odd or even?
num=int(input("enter number:"))
if(num%2==0):
    print("even")
else:
    print("odd")

#WAP to find the greatest of 3 numbers entered by the user?
num1=int(input("enter num1:"))
num2=int(input("enter num2:"))
num3=int(input("enter num3:"))
# if(num1>num2):             
#     print("num1 is greatest")
# elif(num2>num3):
#     print("num2 is greatest")
# else:
#     print("num3 is greatest")
if((num1>=num2)&(num1>=num3)):
    print("num1 is greatest")
elif(num2>=num3):
    print("num2 is greatest")
else:
    print("num3 is greatest")



#WAP to check if a number is a multiple of 7 or not?

m=84
if(m%7==0):
    print("divible")
else:
    print("not divisble")