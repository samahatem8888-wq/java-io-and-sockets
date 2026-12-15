# Java I/O and sockets practice

Six small standalone programs I wrote while learning Java's file I/O and networking classes. Each file has its own `main`, so they run independently rather than as one application.

## What's in here

### `file-io/`
- **`readfileSeqChar.java`** reads the same text file five ways: byte by byte with `FileInputStream`, decoded through `InputStreamReader` with UTF-8, through `FileReader`, then line by line with a `BufferedReader` over each of those. Reading raw bytes and casting each one to `char` mangles accented characters; the reader classes decode them properly.
- **`writeTextToFile.java`** writes the same text with `FileOutputStream`, `OutputStreamWriter`, `FileWriter` and `BufferedWriter`, then asks for one line at the keyboard and appends it.
- **`writeandReadObject.java`** writes a `Student` object with `ObjectOutputStream` and reads it back with `ObjectInputStream` (the class needs `implements Serializable`), then stores and parses the same data as comma-separated text. Uses try-with-resources so the streams close on their own.

### `networking/`
- **`WhoisClass.java`** opens a socket to `whois.internic.net` on port 43, sends a domain name and prints the raw WHOIS reply. Falls back to `google.com` when no argument is given.
- **`ChatServerCon.java`** is a one-client server on port 5000. It prints each line the client sends until it reads `exit`.
- **`ChatClientCon.java`** is the client half: reads lines from the keyboard and sends them to `localhost:5000`.

## Compile and run

You need a JDK (`javac` and `java`). Everything here was compiled and run with JDK 21.

Compile and run each folder from inside it, because the programs read and write files in the current directory.

**File I/O**

```
cd file-io
javac *.java
java readfileSeqChar
java writeTextToFile
java writeandReadObject
```

`readfileSeqChar` needs a `test.txt` in the same folder. The one in this repo is a small sample, with an accented character in it so the difference between the byte reader and the character readers actually shows. `writeTextToFile` writes `outtest.txt` and waits for a line of input. `writeandReadObject` creates `student.dat` and `student.txt`.

**Networking**

```
cd networking
javac *.java
java WhoisClass [domain]
```

`WhoisClass` needs outbound access to port 43; many campus and office networks block it. The chat pair needs two terminals, server first:

```
java ChatServerCon     # terminal 1, waits for a client
java ChatClientCon     # terminal 2, type lines, "exit" to close
```

## What I practised

- The difference between byte streams and character streams, and why it matters for non-ASCII text
- Wrapping streams: `FileOutputStream` into `OutputStreamWriter` into `BufferedWriter`
- Closing resources with try-with-resources instead of a `finally` block
- `Serializable` and writing objects to disk
- Storing records as text and parsing them back with `split`
- Sockets: `Socket`, `ServerSocket`, `accept`, and reading and writing through streams
- A one-word text protocol (`exit` closes the connection)

## Notes

- Classes are in the default package and each file name matches its class name, so `javac *.java` is enough.
- `writeTextToFile` reopens `outtest.txt` in overwrite mode for each writer, so the file ends up holding only the last block's output plus the line typed at the keyboard.
- The comments in the source are my own study notes from when I wrote these.
