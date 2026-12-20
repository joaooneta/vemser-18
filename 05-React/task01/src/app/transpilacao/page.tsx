import TopicBlock from "@/components/TopicBlock";

export default function TranspilacaoPage() {
  return (
    <TopicBlock
      imageSrc="/images/transpilacao-ts-js.jpeg"
      imageAlt="Ilustração de dois blocos de código conectados por uma seta atravessando um prisma, representando a transpilação de TypeScript para JavaScript"
      title="Transpilação de TS para JS"
      backHref="/"
      preload
    >
      <p>
        Navegadores e o runtime Node.js tradicional não executam anotações de
        tipo do TypeScript diretamente. Por isso, arquivos{" "}
        <code className="font-mono text-emerald-400">.ts</code> e{" "}
        <code className="font-mono text-emerald-400">.tsx</code> passam pela{" "}
        <strong>transpilação</strong>: os tipos são verificados e removidos,
        gerando JavaScript puro (
        <code className="font-mono text-emerald-400">.js</code>) compatível com
        as regras definidas no{" "}
        <code className="font-mono text-emerald-400">tsconfig.json</code>.
      </p>

      <div className="space-y-2 pt-2">
        <h2 className="text-lg font-semibold text-slate-50">
          Principais ferramentas
        </h2>
        <ul className="list-disc space-y-2 pl-5 text-sm sm:text-base">
          <li>
            <strong className="text-slate-50">
              tsc (TypeScript Compiler):
            </strong>{" "}
            realiza a checagem estática de tipos e pode emitir os arquivos{" "}
            <code className="font-mono text-emerald-400">.js</code>.
          </li>
          <li>
            <strong className="text-slate-50">SWC / esbuild / Babel:</strong>{" "}
            transpiladores usados por ferramentas como Next.js e Vite para
            converter TS e JSX em JS com alta velocidade (geralmente mantendo a
            checagem de tipos com{" "}
            <code className="font-mono text-emerald-400">tsc --noEmit</code>).
          </li>
        </ul>
      </div>

      <div className="grid grid-cols-1 gap-4 pt-2">
        <div className="rounded-lg border border-slate-700 bg-slate-900 p-4">
          <p className="mb-2 text-xs font-semibold uppercase tracking-wider text-emerald-400">
            Entrada (TypeScript)
          </p>
          <pre className="whitespace-pre-wrap break-words font-mono text-sm text-slate-50">
            <code>{`function somar(a: number, b: number): number {
  return a + b;
}`}</code>
          </pre>
        </div>

        <div className="rounded-lg border border-slate-700 bg-slate-900 p-4">
          <p className="mb-2 text-xs font-semibold uppercase tracking-wider text-emerald-400">
            Saída (JavaScript)
          </p>
          <pre className="whitespace-pre-wrap break-words font-mono text-sm text-slate-50">
            <code>{`function somar(a, b) {
  return a + b;
}`}</code>
          </pre>
        </div>
      </div>
    </TopicBlock>
  );
}
