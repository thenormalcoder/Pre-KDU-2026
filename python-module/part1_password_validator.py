# password = input("Enter password: ")
# confirm = input("Confirm password: ")

# length1 = len(password)
# length2 = len(confirm)

# lengths_match = (length1 == length2)
# strings_match = (password == confirm)

# print("Length 1:", length1)
# print("Length 2:", length2)
# print("Lengths match:", lengths_match)
# print("Strings match:", strings_match)



password = input("Enter password: ")
confirm = input("Confirm password: ")

length_ok = len(password) >= 8
alphanumeric_ok = password.isalnum()        
match_ok = (password == confirm)

print("Length 1:", len(password))
print("Length 2:", len(confirm))
print("Lengths match:", len(password) == len(confirm))
print("Passwords match:", match_ok)
print("At least 8 characters:", length_ok)
print("Alphanumeric requirement met:", alphanumeric_ok)


