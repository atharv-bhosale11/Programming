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
