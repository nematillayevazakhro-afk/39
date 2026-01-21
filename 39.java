import os

repo_path = "/path/to/your/repo"
file_name = "example.txt"
commit_message = "Added example.txt"

os.chdir(repo_path)

# Fayl yaratish
with open(file_name, "w") as f:
    f.write("Bu Git mini proyekt uchun fayl.")

# Git komandalarini bajarish
os.system(f"git add {file_name}")
os.system(f'git commit -m "{commit_message}"')
os.system("git push")

print(f"✅ {file_name} fayli commit va push qilindi!")
