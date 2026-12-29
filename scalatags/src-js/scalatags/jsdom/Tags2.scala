package scalatags
package jsdom
import org.scalajs.dom
import org.scalajs.dom.html
import scalatags.generic.Util
trait Tags2 extends generic.Tags2[dom.Element, dom.Element, dom.Node] with TagFactory{
   // Document Metadata
   lazy val title: ConcreteHtmlTag[html.Title] = typedTag[html.Title]("title")
   lazy val style: ConcreteHtmlTag[html.Style] = typedTag[html.Style]("style")
   // Scripting
   lazy val noscript: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("noscript")
   // Sections
   lazy val section: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("section")
   lazy val nav: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("nav")
   lazy val article: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("article")
   lazy val aside: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("aside")
   lazy val address: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("address")
   lazy val main: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("main")
   // Text level semantics
   lazy val q: ConcreteHtmlTag[html.Quote] = typedTag[html.Quote]("q")
   lazy val dfn: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("dfn")
   lazy val abbr: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("abbr")
   lazy val data: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("data")
   lazy val time: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("time")
   lazy val `var`: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("var")
   lazy val samp: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("samp")
   lazy val kbd: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("kbd")
   lazy val math: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("math")
   lazy val mark: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("mark")
   lazy val ruby: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("ruby")
   lazy val rt: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("rt")
   lazy val rp: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("rp")
   lazy val bdi: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("bdi")
   lazy val bdo: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("bdo")
   // Forms
   lazy val keygen: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("keygen", void = true)
   lazy val output: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("output")
   lazy val progress: ConcreteHtmlTag[html.Progress] = typedTag[html.Progress]("progress")
   lazy val meter: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("meter")
   // Interactive elements
   lazy val details: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("details")
   lazy val summary: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("summary")
   lazy val command: ConcreteHtmlTag[html.Element] = typedTag[html.Element]("command", void = true)
   lazy val menu: ConcreteHtmlTag[html.Menu] = typedTag[html.Menu]("menu")
 }
