import { createElement, Check, Plus, Trash2, Code2 } from "lucide";

export const appIcons = {
  check: Check,
  plus: Plus,
  trash: Trash2,
  code: Code2,
} as const;

export function createIconSvg(name: keyof typeof appIcons): SVGElement {
  return createElement(appIcons[name]);
}
