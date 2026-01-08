export interface Poll {
  id: number;
  question: string;
  options: Option[];
}

export interface Option {
  optionText: string;
  voteCount: number;
}

