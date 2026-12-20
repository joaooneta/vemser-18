import Image from "next/image";
import Link from "next/link";
import { ReactNode } from "react";

interface TopicBlockProps {
  imageSrc: string;
  imageAlt: string;
  title: string;
  children: ReactNode;
  backHref?: string;
  backLabel?: string;
  preload?: boolean;
}

export default function TopicBlock({
  imageSrc,
  imageAlt,
  title,
  children,
  backHref,
  backLabel = "Voltar para o início",
  preload = false,
}: TopicBlockProps) {
  return (
    <article className="overflow-hidden rounded-xl border border-slate-700 bg-slate-800">
      <div className="relative aspect-video w-full bg-slate-900">
        <Image
          src={imageSrc}
          alt={imageAlt}
          fill
          preload={preload}
          sizes="(max-width: 896px) 100vw, 896px"
          className="object-cover"
        />
      </div>

      <div className="space-y-4 p-4 sm:p-6">
        <h1 className="text-2xl font-bold tracking-tight text-slate-50 sm:text-3xl">
          {title}
        </h1>

        <div className="max-w-[65ch] space-y-3 text-base leading-relaxed text-slate-300">
          {children}
        </div>

        {backHref && (
          <div className="pt-2">
            <Link
              href={backHref}
              className="inline-block py-2 text-sm font-semibold text-emerald-500 transition-colors hover:text-emerald-400"
            >
              {backLabel}
            </Link>
          </div>
        )}
      </div>
    </article>
  );
}
