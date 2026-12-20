import type { Metadata } from "next";
import { Inter, JetBrains_Mono } from "next/font/google";
import "./globals.css";
import Header, { NavItem } from "@/components/Header";
import Footer from "@/components/Footer";

const inter = Inter({
  subsets: ["latin"],
  variable: "--font-inter",
  display: "swap",
});

const jetbrainsMono = JetBrains_Mono({
  subsets: ["latin"],
  variable: "--font-jetbrains-mono",
  display: "swap",
});

export const metadata: Metadata = {
  title: "Next Mastery",
  description:
    "Guia visual para masterizar transpilação TS para JS, React com Vite e Next.js.",
};

const navLinks: NavItem[] = [
  { label: "Início", href: "/" },
  { label: "TS → JS", href: "/transpilacao" },
  { label: "React + Vite", href: "/react-vite" },
  { label: "Next.js", href: "/nextjs" },
];

export default function RootLayout({ children }: LayoutProps<"/">) {
  return (
    <html
      lang="pt-BR"
      className={`${inter.variable} ${jetbrainsMono.variable}`}
    >
      <body className="flex min-h-screen flex-col bg-slate-900 font-sans text-slate-50 antialiased">
        <Header title="Next Mastery" links={navLinks} />

        <main className="mx-auto w-full max-w-4xl flex-1 px-4 py-6 sm:px-6 sm:py-10">
          {children}
        </main>

        <Footer author="João Matheus Oneta" year={2026} />
      </body>
    </html>
  );
}
