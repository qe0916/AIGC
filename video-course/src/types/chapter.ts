import type { Lesson } from '@/types/lesson.ts'

export interface Chapter {
  id: number
  title: string
  status: string
  lessons: Lesson[]
}
