import type { Node } from "./Node";

export class FileNode implements Node {
  constructor(private name: string, private data: string) {}

  display(indent: string = ""): void {
    console.log(`${indent}📄 ${this.name}`);
  }

  getName(): string {
    return this.name;
  }
}