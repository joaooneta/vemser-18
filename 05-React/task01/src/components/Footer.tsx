interface FooterProps {
  author: string;
  year: number;
}

export default function Footer({ author, year }: FooterProps) {
  return (
    <footer className="mt-auto border-t border-slate-700 bg-slate-800">
      <div className="mx-auto max-w-4xl px-4 py-5 text-center text-sm text-slate-300 sm:px-6">
        {year} — {author}. Next Mastery · Desenvolvido com Next.js (App Router)
        e Tailwind CSS.
      </div>
    </footer>
  );
}
