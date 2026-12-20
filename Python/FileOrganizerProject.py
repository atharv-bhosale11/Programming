import os
import shutil
from pathlib import Path
from collections import defaultdict

class FileOrganizer:

    def __init__(self, directory):

        self.directory = Path(directory) 

        self.file_types = {

            "Images": [".jpg", ".jpeg", ".png", ".gif", ".webp"],

            "Documents": [".pdf", ".docx", ".txt", ".xlsx", ".pptx"],

            "Videos": [".mp4", ".mkv", ".avi", ".mov"],

            "Audio": [".mp3", ".wav", ".aac"],

            "Programs": [".py", ".java", ".cpp", ".c", ".exe"],

            "Archives": [".zip", ".rar", ".7z"]

        }

    def get_category(self, extension):

        for category, extensions in self.file_types.items():

            if extension.lower() in extensions:

                return category

        return "Others"

     def organize(self):

        if not self.directory.is_dir():

            print("Invalid directory!")

            return

        file_count = defaultdict(int)

        for file in self.directory.iterdir():

            if file.is_file():

                category = self.get_category(file.suffix)

                destination = self.directory / category

                destination.mkdir(exist_ok=True)

                target = destination / file.name

                # Avoid overwriting existing files
                if target.exists():

                    print(f"Skipped duplicate: {file.name}")

                    continue

                try:

                    shutil.move(str(file), str(target))

                    file_count[category] += 1

                    print(f"Moved: {file.name} -> {category}")

                except OSError as error:

                    print(f"Error: {error}")

                print("\n========== SUMMARY ==========")

        for category, count in file_count.items():

            print(f"{category}: {count} files")

        print("\nOrganization Completed!")

if __name__ == "__main__":

    folder = input("Enter folder path: ")

    organizer = FileOrganizer(folder)

    organizer.organize()
