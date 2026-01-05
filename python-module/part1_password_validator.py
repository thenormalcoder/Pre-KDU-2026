password = input("Enter password: ")
confirm = input("Confirm password: ")

print("Length 1:", len(password))
print("Length 2:", len(confirm))
print("Lengths match:", len(password) == len(confirm))
print("Strings match:", password == confirm)
