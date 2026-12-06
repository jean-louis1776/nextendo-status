import { pages } from "./content.js"

function Paragraph({ part }) {
  if (typeof part === "string") return <p>{part}</p>
  return (
    <p className="legal-callout">
      {part.before}
      <a className="legal-issues" href={part.href}>{part.link}</a>
      {part.after}
    </p>
  )
}

export default function Legal({ kind }) {
  const page = pages[kind] ?? pages.terms
  return (
    <>
      <div className="backdrop" aria-hidden="true">
        <span className="blob b1" />
        <span className="blob b2" />
        <span className="blob b3" />
      </div>
      <main className="legal-wrap">
        <div className="legal-top">
          <a className="brand" href="/"><i />NexStatus</a>
          <a className="back" href="/">Back to home</a>
        </div>
        <article className="glass legal-card">
          <h1>{page.title}</h1>
          <p className="legal-date">Last updated: {page.updated}</p>
          {page.sections.map((section) => (
            <section key={section.heading}>
              <h2>{section.heading}</h2>
              {section.paragraphs?.map((part) => (
                <Paragraph key={typeof part === "string" ? part : part.link} part={part} />
              ))}
              {section.list && (
                <ul>
                  {section.list.map((item) => <li key={item}>{item}</li>)}
                </ul>
              )}
            </section>
          ))}
        </article>
      </main>
    </>
  )
}
