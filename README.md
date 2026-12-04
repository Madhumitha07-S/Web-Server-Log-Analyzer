# Web Server Log Analyzer using Hadoop MapReduce

## Project Overview

Web Server Log Analyzer is a Java-based Big Data project that analyzes website access logs using Apache Hadoop MapReduce.

Whenever a user visits a website, the web server generates a log entry containing information such as the user's IP address, request time, requested page, HTTP method, and response status code.

This project collects those logs, stores them in Hadoop Distributed File System (HDFS), and processes them using MapReduce to generate useful analytics.

## Objectives

- Generate website access logs using a Java web server.
- Store log files in HDFS.
- Process large log files using Hadoop MapReduce.
- Calculate total website requests.
- Identify successful and failed requests.
- Analyze the number of visits to each webpage.
- Generate a readable analytics report.

## Technologies Used

- Java
- Apache Hadoop 3.3.6
- HDFS
- MapReduce
- Y- Ubuntu on WSL2

## System Workflow

1. The Java Web Server runs on localhost port 8080.
2. Users visit different website pages.
3. The server generates access log entries.
4. The log file is copied into the Hadoop input directory.
5. HDFS stores the input log file.
6. The Java MapReduce program processes the logs.
7. The Mapper extracts page paths and HTTP status codes.
8. The Combiner performs intermediate counting.
9. The Reducer calculates the final statistics.
10. Hadoop stores the analytics output in HDFS.
11. The Java ReportFormatter generates a readable report.

## Architecture

Java Web Server
       |
       v
Access Log File
       |
       v
HDFS Input
       |
       v
MapReduce Processing
       |
       v
Mapper -> Combiner -> Reducer
       |
       v
HDFS Output
       |
       v
Java Report Formatter
       |
       v
Final Analytics Report

## How to Run the Project

### 1. Start Hadoop Services

Start HDFS:

```bash
start-dfs.sh

start yarn:

start-yarn.sh

Start the Java Web Server

cd website
javac LogServer.java
java LogServer

The server will run at:

http://localhost:8080

Generate Website Logs

Visit these URLs in your browser:

- http://localhost:8080/home
- http://localhost:8080/products
- http://localhost:8080/login
- http://localhost:8080/unknown

Return to the project directory:

cd ..
cp logs/access.log input/access.log

Upload Logs to HDFS:

hdfs dfs -mkdir -p /input
hdfs dfs -put -f input/access.log /input/


Compile the MapReduce Program:

javac -classpath "$(hadoop classpath)" -d build src/LogAnalyzer.java

Create the JAR File:

jar -cvf log-analyzer.jar -C build/ .

Run the MapReduce Job:

hdfs dfs -rm -r -f /output
hadoop jar log-analyzer.jar LogAnalyzer /input/access.log /output

Download the Hadoop Output:

hdfs dfs -get -f /output/part-r-00000 output/

Generate the Final Report:

javac -d build src/ReportFormatter.java
java -cp build ReportFormatter output/part-r-00000

Sample Output:

===== WEB SERVER ANALYTICS =====

Total Requests: 12
Successful Requests: 6
Failed Requests: 6

===== PAGE VISITS =====

/ : 2
/favicon.ico : 1
/home : 2
/login : 1
/products : 3
/unknown : 3

Future Enhancements

- Analyze HTTP 500 server errors.
- Identify the most visited webpage.
- Support larger web server log files.
- Generate graphical analytics reports.
- Add date-wise traffic analysis.


**Important:** These instructions assume Hadoop is already installed and configured, as it is in your environment. Also, the web server should remain running in its own terminal while you generate requests.

Save with **Ctrl + O**, Enter, then **Ctrl + X**.

Tell me when done.
