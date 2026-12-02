class FileManager:

    def __init__(self, filename, mode):
        self.filename = filename
        self.mode = mode

    def __enter__(self):

        self.file = open(self.filename, self.mode)

        print("File Opened Successfully.") 

        return self.file

    def __exit__(self, exc_type, exc_value, traceback):

        self.file.close()

        print("File Closed Successfully.")


with FileManager("sample.txt", "w") as file:

    file.write("Learning Python Context Managers.")

    file.write("\nUnderstanding Enter and Exit Methods.")
