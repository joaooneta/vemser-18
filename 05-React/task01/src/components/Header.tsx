import Link from "next/link";

export interface NavItem {
  label: string;
  href: string;
}

interface HeaderProps {
  title: string;
  links: NavItem[];
}

export default function Header({ title, links }: HeaderProps) {
  return (
    <header className="border-b border-slate-700 bg-slate-800">
      <div className="mx-auto flex max-w-4xl flex-col gap-3 px-4 py-4 sm:flex-row sm:items-center sm:justify-between sm:px-6">
        <Link
          href="/"
          className="w-fit text-lg font-bold tracking-tight text-slate-50 transition-colors hover:text-emerald-400"
        >
          {title}
        </Link>

        <nav
          aria-label="Navegação principal"
          className="flex flex-wrap items-center gap-x-4 gap-y-1 sm:gap-x-6"
        >
          {links.map((item) => (
            <Link
              key={item.href}
              href={item.href}
              className="py-2 text-sm font-medium text-slate-300 transition-colors hover:text-emerald-400"
            >
              {item.label}
            </Link>
          ))}
        </nav>
      </div>
    </header>
  );
}
