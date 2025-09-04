# Stay Strong ChatBot - Assignment 2 (HIT238 THE MOBILE PARADIGM)

**Student:** Nguyen Hao Vo (Kevin Vo), **ID:** s377196


## Overview
Chat-first Android prototype aligned with **AIMhi Stay Strong** for Aboriginal teens, supervised by **Dr. Cat Kutay**, Charles Darwin University. Guides the flow **Family → Strengths → Worries → SMART Goal → Summary** with crisis detection (**000 / Lifeline 13 11 14 / 13YARN 13 92 76**). Offline-first; content/rules live in local JSON.

## Persona & User Story
**Persona:** *Kevin Birrani (16)* — remote NT, low-end Android, patchy 3G; values culture/family; loves music & dancing; prefers simple, private guidance.

**User Story:**  
_As an Aboriginal teen, I want to yarn with a Stay Strong bot to map my supports → strengths → worries → one small SMART goal, so that I have a simple plan this week and feel more in balance._

**Acceptance (short):** `start → Family → Strengths → Worries → SMART Goal (What/Who/When/Why) → summary`.  
Crisis language → safety message & pause.

---
## Setup & Run
1. Open **Android Studio** → **Open**: `Assignment2/NguyenHaoVo_s377196/`
2. Select an emulator (**Medium Phone API 36**) and **Run**.
3. Entry: `MainActivity` → chat screen  
4. Intent schema: `app/src/main/assets/staystrongintent.json`

## Quick test script
1. start, let's go
2. Nan, Aunty Meg
3. listening to music, dancing 
4. healh problems, helath issues
5. keep fits starts from tomorrow
6. summary

## Data Pipeline
`CSV intents → transform → JSON (assets) → SchemaLoader → Matcher + Conversation → PlanStore (summary)`  
Offline-first; no network; non-PII logs.

## Contribution
- Keep prompts/keywords in **JSON** (no hardcode).
- Follow **SOLID** layout: SchemaLoader / IntentMatcher / ConversationManagement / PlanStore.