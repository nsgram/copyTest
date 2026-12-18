GatewayPilot is an Electron desktop application that orchestrates AI agents across the AetnaSales-Gateway repositories to automate the software development lifecycle.

It has two halves:

1. Classic Run — the original single-agent wizard where you pick an agent (impact analysis, implement story, review, commit & PR, or DevAgent which chains them all) and it runs one repository at a time in an interactive terminal.
2. AI-DLC Workflows — the platform added on top, which runs a multi-stage pipeline (intake → repository analysis → impact analysis & design → implementation → review & security → validation → packaging → delivery) across multiple repositories in parallel, with approval gates, cost tracking, resumable sessions, and one consolidated result per run.

In short: you give it a Jira story and your repositories, and it analyses the impact, implements the code with tests, reviews it, and opens a pull request — with a person approving at every decision point.


  GatewayPilot — AI-Driven Development Lifecycle Platform

GatewayPilot is an enterprise desktop application that automates the software development lifecycle for the AetnaSales-Gateway portfolio using AI agents orchestrated through Claude Code.

Purpose: To reduce manual development effort, enforce consistent quality standards, and accelerate delivery across multiple repositories — while keeping a human in control at every critical decision point.

What it does:
- Analyses the impact of a Jira story across Angular and Java/Spring repositories
- Generates implementation code, database scripts, and unit tests aligned to acceptance criteria
- Performs automated code review covering correctness, security (OWASP), performance, and cross-repository API contracts
- Runs validation including secret scanning, build verification, and test execution
- Produces fully traced pull requests with requirement-to-evidence traceability
- Delivers consolidated reports: impact analysis, implementation documents, review findings, and release readiness assessments

Key capabilities:
- Multi-repository orchestration with dependency-aware execution ordering
- Human approval gates before code is written and before anything is pushed
- Real token and cost tracking per stage and per run
- Role-based access control with a full audit trail
- Resumable workflows that survive application restarts

Value delivered: What traditionally requires days of manual analysis, implementation, review, and coordination across teams is completed in minutes with full documentation, traceability, and quality assurance — without bypassing human oversight.
