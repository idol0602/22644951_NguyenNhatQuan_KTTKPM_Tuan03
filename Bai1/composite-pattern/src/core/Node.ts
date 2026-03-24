export interface Node {
  display(indent?: string): void;
  getName(): string;
}