
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class MembershipService {

  constructor() {}
  requestJoin(clubId: number) {
    const userId = localStorage.getItem('userId');
    let requests = JSON.parse(localStorage.getItem('requests') || '[]');
    const exists = requests.find((r: any) =>
      r.userId == userId && r.clubId == clubId
    );
    if (!exists) {
      requests.push({
        userId: Number(userId),
        clubId: clubId,
        status: 'PENDING'
      });
      localStorage.setItem('requests', JSON.stringify(requests));
    }
  }
  isMember(clubId: number): boolean {
    const userId = localStorage.getItem('userId');
    const requests = JSON.parse(localStorage.getItem('requests') || '[]');
    return requests.some((r: any) =>
      r.userId == userId &&
      r.clubId == clubId &&
      r.status === 'ACCEPTED'
    );
  }
  acceptMember(userId: number, clubId: number) {
    let requests = JSON.parse(localStorage.getItem('requests') || '[]');
    requests = requests.map((r: any) => {
      if (r.userId == userId && r.clubId == clubId) {
        r.status = 'ACCEPTED';
      }
      return r;
    });
    localStorage.setItem('requests', JSON.stringify(requests));
  }
  getRequests() {
    return JSON.parse(localStorage.getItem('requests') || '[]');
  }
}