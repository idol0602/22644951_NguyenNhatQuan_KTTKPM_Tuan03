import type { Node } from "./Node";

export class Folder implements Node {
  private children: Node[] = [];

  constructor(private name: string) {}

  add(node: Node): void {
    this.children.push(node);
  }

  remove(node: Node): void {
    this.children = this.children.filter(n => n !== node);
  }

  display(indent: string = ""): void {
    console.log(`${indent}📁 ${this.name}`);
    this.children.forEach(child => child.display(indent + "  "));
  }

  getName(): string {
    return this.name;
  }
}