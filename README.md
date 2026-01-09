## File Converter CLI

JSON <--> CSV

XML <--> JSON

CSV <--> XML

### Usage
```bash
java -jar file-converter.jar \
 --input input.json \
 --output output.xml
```

### Examples
JSON → XML
```json
{
    "hello": 123,
    "goodbye": "some text",
    "something": {
        "this": "is",
        "a": ["j", "s", 0, "n"]
    }
}
```
```xml
<root>
  <hello>123</hello>
  <goodbye>some text</goodbye>
  <something>
    <this>is</this>
    <a>j</a>
    <a>s</a>
    <a>0</a>
    <a>n</a>
  </something>
</root>
```
---
CSV → XML
```json
"good","bad","some"
"1","hey","no"
"2","time","here"
"3","secoond","anti"
"4","jupiter","178"
```
```xml
<root>
  <rows>
    <good>1</good>
    <bad>hey</bad>
    <some>no</some>
  </rows>
  <rows>
    <good>2</good>
    <bad>time</bad>
    <some>here</some>
  </rows>
  <rows>
    <good>3</good>
    <bad>secoond</bad>
    <some>anti</some>
  </rows>
  <rows>
    <good>4</good>
    <bad>jupiter</bad>
    <some>178</some>
  </rows>
</root>
```
---