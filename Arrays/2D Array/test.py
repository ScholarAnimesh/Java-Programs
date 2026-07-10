import os
for i in range(1,11):
    folder_name=f"Folder_{i}"
    os.makedirs(folder_name)

    file_name = f"{folder_name}/file.txt"
    with open(file_name,'w') as file:
        file.write(f"This is my file{folder_name}\n")
print("Folder and text files created successfully...")
