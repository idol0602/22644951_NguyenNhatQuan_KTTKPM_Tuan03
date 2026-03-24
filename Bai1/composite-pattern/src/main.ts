import { FileNode } from "./core/FileNode";
import { Folder } from "./core/Folder";

const root = new Folder("Root"); 

const file1 = new FileNode("file1.txt", "data1");
const file2 = new FileNode("file2.txt", "data2");

const subFolder = new Folder("SubFolder");
const file3 = new FileNode("file3.txt", "data3");

subFolder.add(file3);

root.add(file1);
root.add(file2);
root.add(subFolder);

root.display();